package simu;

import javafx.application.Application;
import simu.view.SimulationView;

/** Starts the JavaFX car wash application. */
public class Main {
    /** Launches the JavaFX application using the supplied command-line arguments. */
    public static void main(String[] args) {
        Application.launch(SimulationView.class, args);
    }
}
