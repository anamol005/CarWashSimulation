package simu.view;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import simu.model.SimulationSettings;

/** Collects and validates the simulation inputs. */
public class SettingsForm extends GridPane {

    private TextField period = new TextField("60");
    private TextField arrivalMin = new TextField("2");
    private TextField arrivalMax = new TextField("5");
    private TextField interiorPercent = new TextField("30");
    private TextField waxPercent = new TextField("30");
    private TextField[] serviceMin = new TextField[4];
    private TextField[] serviceMax = new TextField[4];

    public SettingsForm() {
        setHgap(8);
        setVgap(8);
        setPadding(new Insets(4));

        addRow(0, small("Setting"), small("Minimum"), small("Maximum"));
        addRow(1, small("Arrival period (min)"), field(period));
        addRow(2, small("Arrival interval (min)"),
                field(arrivalMin), field(arrivalMax));

        String[] names = {"Payment (min)", "Washing (min)",
                "Interior cleaning (min)", "Waxing (min)"};
        String[] mins = {"1", "4", "5", "3"};
        String[] maxs = {"2", "6", "8", "5"};

        for (int i = 0; i < 4; i++) {
            serviceMin[i] = new TextField(mins[i]);
            serviceMax[i] = new TextField(maxs[i]);
            addRow(i + 3, small(names[i]),
                    field(serviceMin[i]), field(serviceMax[i]));
        }

        Label packageTitle = new Label("PACKAGE DISTRIBUTION");
        packageTitle.setStyle("-fx-font-weight: bold; -fx-text-fill: #123F70;");
        add(packageTitle, 0, 7, 3, 1);
        addRow(8, small("Interior package (%)"), field(interiorPercent));
        addRow(9, small("Wax package (%)"), field(waxPercent));
        Label basic = small("Basic package uses remaining %");
        add(basic, 0, 10, 3, 1);
    }

    private Label small(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: 11px; -fx-text-fill: #24384D;");
        return label;
    }

    private TextField field(TextField field) {
        field.setPrefWidth(66);
        field.setMaxWidth(66);
        field.setStyle("-fx-background-radius: 5; -fx-border-color: #C7D7E8; -fx-border-radius: 5;");
        return field;
    }

    public SimulationSettings readSettings() {
        SimulationSettings settings = new SimulationSettings();
        settings.setEndTime(readPositive(period, "Arrival period"));

        double min = readPositive(arrivalMin, "Minimum arrival interval");
        double max = readPositive(arrivalMax, "Maximum arrival interval");
        checkRange(min, max, "Arrival interval");
        settings.setArrival(min, max);

        String[] names = {"Payment", "Washing", "Interior cleaning", "Waxing"};
        for (int i = 0; i < 4; i++) {
            min = readPositive(serviceMin[i], names[i] + " minimum");
            max = readPositive(serviceMax[i], names[i] + " maximum");
            checkRange(min, max, names[i]);
            settings.setService(i, min, max);
        }

        int interior = readPercent(interiorPercent, "Interior percentage");
        int wax = readPercent(waxPercent, "Wax percentage");
        if (interior + wax > 100) {
            throw new IllegalArgumentException(
                    "Interior and wax percentages must total at most 100.");
        }
        settings.setPackages(interior, wax);
        return settings;
    }

    private double readPositive(TextField field, String name) {
        double value;
        try {
            value = Double.parseDouble(field.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + " must be a number.");
        }
        if (!(value > 0 && value <= Double.MAX_VALUE)) {
            throw new IllegalArgumentException(name + " must be positive.");
        }
        return value;
    }

    private int readPercent(TextField field, String name) {
        int value;
        try {
            value = Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + " must be a whole number.");
        }
        if (value < 0 || value > 100) {
            throw new IllegalArgumentException(name + " must be from 0 to 100.");
        }
        return value;
    }

    private void checkRange(double min, double max, String name) {
        if (max < min) {
            throw new IllegalArgumentException(name + " maximum must be at least minimum.");
        }
    }
}
