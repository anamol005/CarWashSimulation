package simu.controller;

import java.io.File;
import java.io.IOException;
import javafx.application.Platform;
import simu.framework.SimulationListener;
import simu.model.MyEngine;
import simu.model.SimulationReport;
import simu.model.SimulationSettings;
import simu.view.SimulationView;

/** Connects user actions, the simulation thread, and the JavaFX window. */
public class SimulationController implements SimulationListener {
    /** Window receiving results and user feedback. */
    private SimulationView view;
    /** Current engine, or null after its results reach the window. */
    private MyEngine engine;
    /** Settings used to start the current run. */
    private SimulationSettings settings;
    /** Latest completed report, or null before completion. */
    private SimulationReport report;
    /** Selected display delay in milliseconds. */
    private long delay = 300;

    /** Connects this controller to the supplied window. */
    public SimulationController(SimulationView view) {
        this.view = view;
    }

    /** Validates inputs and starts a new simulation thread when inputs are valid. */
    public void startSimulation() {
        try {
            settings = view.readSettings();
        } catch (IllegalArgumentException e) {
            view.showResults("Input error\n" + e.getMessage());
            return;
        }

        report = null;
        engine = new MyEngine(settings, this);
        engine.setDelay(delay);
        engine.setDaemon(true);

        view.setRunning(true);
        view.showSaveMessage("");
        view.showResults("Simulation running...");
        engine.start();
    }

    /** Adds change in milliseconds, keeping the display delay between 50 and 1000. */
    public void changeDelay(long change) {
        delay = delay + change;

        if (delay < 50) {
            delay = 50;
        } else if (delay > 1000) {
            delay = 1000;
        }

        if (engine != null) {
            engine.setDelay(delay);
        }

        view.showDelay(delay);
    }

    /** Pauses the current simulation. */
    public void pauseSimulation() {
        if (engine != null) {
            engine.pauseSimulation();
        }
    }

    /** Resumes the current simulation. */
    public void resumeSimulation() {
        if (engine != null) {
            engine.resumeSimulation();
        }
    }

    /** Stops the current run and clears the dashboard. */
    public void resetSimulation() {
        if (engine != null) {
            engine.interrupt();
            engine.resumeSimulation();
            engine = null;
        }
        report = null;
        view.setRunning(false);
        view.resetDisplay();
    }

    /** Adds a timestamped event to the event log. */
    public void eventMessage(double time, String message) {
        Platform.runLater(() -> view.addEvent(time, message));
    }

    /** Updates utilization and package counts. */
    public void statistics(double[] utilization, int[] packageCounts) {
        Platform.runLater(() -> view.updateStatistics(utilization, packageCounts));
    }

    /** Saves the completed report to the chosen file and handles errors or cancellation. */
    public void saveResults() {
        if (report == null) {
            return;
        }

        File file = view.chooseResultsFile();

        if (file == null) {
            return;
        }

        try {
            report.save(file);
            view.showSaveMessage("Saved to " + file.getAbsolutePath());
        } catch (IOException e) {
            view.showSaveMessage("Could not save the report: " + e.getMessage());
        }
    }

    /** Schedules the supplied snapshot for drawing on the JavaFX thread. */
    public void updated(double time, int[] queues, boolean[] busy, int count) {
        Platform.runLater(() -> view.draw(time, queues, busy, count));
    }

    /** Creates the completed report and restores controls on the JavaFX thread. */
    public void finished(String results) {
        Platform.runLater(() -> {
            report = new SimulationReport(settings, results);
            view.showResults(report.getText());
            view.setRunning(false);
            engine = null;
        });
    }
}
