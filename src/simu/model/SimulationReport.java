package simu.model;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

/** Keeps the completed run settings and results as a text report. */
public class SimulationReport {
    /** Snapshot of the completed run's settings and results. */
    private String text;

    /** Copies the supplied settings and result text into a completed report. */
    public SimulationReport(SimulationSettings settings, String results) {
        text = "Car Wash Simulation\n\nInput settings\n";
        text += "All model times are in minutes.\n";
        text += "Arrival and service times use uniform distributions.\n";
        text += "Arrival period: " + settings.getEndTime() + "\n";
        text += "Arrival interval: " + settings.getArrivalMin()
                + " to " + settings.getArrivalMax() + "\n";

        String[] names = {
                "Payment", "Washing", "Interior cleaning", "Waxing"
        };

        for (int i = 0; i < names.length; i++) {
            text += names[i] + " service time: "
                    + settings.getServiceMin(i) + " to "
                    + settings.getServiceMax(i) + "\n";
        }

        int interior = settings.getInteriorPercent();
        int wax = settings.getWaxPercent();

        text += "Basic package: " + (100 - interior - wax) + "%\n";
        text += "Interior package: " + interior + "%\n";
        text += "Wax package: " + wax + "%\n";
        text += "Cars already inside finish after arrivals stop.\n";
        text += "\nResults\n" + results;
    }

    /** Returns the report text, including the run's input settings. */
    public String getText() {
        return text;
    }

    /** Writes the report to file as UTF-8 and throws IOException if saving fails. */
    public void save(File file) throws IOException {
        PrintWriter writer = new PrintWriter(file, "UTF-8");
        writer.print(text);
        writer.close();

        if (writer.checkError()) {
            throw new IOException("The report could not be written.");
        }
    }
}
