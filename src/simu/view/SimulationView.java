package simu.view;

import java.io.File;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Slider;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.Priority;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import simu.controller.SimulationController;
import simu.model.SimulationSettings;

/** Main dashboard arranged to match the approved car wash design. */
public class SimulationView extends Application {

    private SettingsForm form = new SettingsForm();
    private WashDisplay display = new WashDisplay();

    private Button startButton = new Button("▶  Start");
    private Button pauseButton = new Button("Ⅱ  Pause");
    private Button resetButton = new Button("↻  Reset");
    private Slider speedSlider = new Slider(0.5, 5.0, 1.0);
    private Button saveButton = new Button("Save Results");

    private Label timeLabel = new Label("◷  Time: 0.0 min");
    private Label carsLabel = new Label("🚘  Cars Finished: 0");
    private Label statusLabel = new Label("Ready");
    private Label speedLabel = new Label("Simulation speed: 1.0x");
    private long currentDelay = 300;

    private TextArea results = new TextArea();
    private TextArea eventLog = new TextArea();
    private ProgressBar[] bars = new ProgressBar[4];
    private Label[] utilizationLabels = new Label[4];

    private Label packageLabel = new Label(
            "Basic (40%)   0 cars\nInterior (30%)   0 cars\nWax (30%)   0 cars"
    );

    private PackageChart packageChart = new PackageChart();

    private SimulationController controller;
    private boolean paused;

    /** Builds the dashboard. */
    public void start(Stage stage) {

        controller = new SimulationController(this);

        startButton.setOnAction(e -> controller.startSimulation());
        pauseButton.setOnAction(e -> togglePause());
        resetButton.setOnAction(e -> controller.resetSimulation());

        // Speed slider
        speedSlider.setShowTickMarks(true);
        speedSlider.setShowTickLabels(true);
        speedSlider.setMajorTickUnit(1.0);
        speedSlider.setMinorTickCount(1);
        speedSlider.setBlockIncrement(0.1);
        speedSlider.setSnapToTicks(false);
        speedSlider.setMaxWidth(Double.MAX_VALUE);

        speedSlider.valueProperty().addListener((obs, oldValue, newValue) -> {
            double speed = newValue.doubleValue();
            long newDelay = Math.round(300.0 / speed);

            controller.changeDelay(newDelay - currentDelay);
        });

        saveButton.setOnAction(e -> controller.saveResults());

        // Header
        Label title = new Label("🚘  Car Wash Simulation");

        title.setStyle(
                "-fx-font-size: 27px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Label subtitle = new Label("│   Discrete-Event Simulation");

        subtitle.setStyle(
                "-fx-font-size: 17px;" +
                        "-fx-text-fill: white;"
        );

        Region headerSpace = new Region();
        HBox.setHgrow(headerSpace, Priority.ALWAYS);

        HBox header = new HBox(
                20, title, subtitle, headerSpace,
                pill(timeLabel), pill(carsLabel), statusLabel
        );

        header.setPadding(new Insets(14, 22, 14, 22));

        header.setStyle(
                "-fx-background-color: linear-gradient(to right, #123F70, #062B55);"
        );

        statusLabel.setStyle(
                "-fx-background-color: #08A63B;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 10 18 10 18;" +
                        "-fx-background-radius: 9;"
        );

        // Left settings panel
        VBox settings = panel(
                section("⚙  Simulation Settings"),
                form
        );

        settings.setPrefWidth(350);
        settings.setMinWidth(330);

        startButton.setMaxWidth(Double.MAX_VALUE);
        pauseButton.setMaxWidth(Double.MAX_VALUE);
        resetButton.setMaxWidth(Double.MAX_VALUE);

        startButton.setStyle(buttonStyle("#079B35", 17));
        pauseButton.setStyle(buttonStyle("#0878D8", 16));
        resetButton.setStyle(buttonStyle("#123F70", 16));

        saveButton.setMaxWidth(Double.MAX_VALUE);

        VBox controls = panel(
                section("Simulation Controls"),
                startButton,
                pauseButton,
                resetButton,
                speedSlider,
                speedLabel,
                saveButton
        );

        VBox left = new VBox(12, settings, controls);
        left.setPrefWidth(350);
        left.setMinWidth(330);

        // Centre live facility
        Label facilityHeading = section(
                "🚘  Car Wash Facility – Live Simulation"
        );

        ScrollPane facilityScroll = new ScrollPane(display);

        facilityScroll.setFitToHeight(true);
        facilityScroll.setFitToWidth(true);
        facilityScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        facilityScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        VBox facility = panel(facilityHeading, facilityScroll);

        facilityScroll.setPrefViewportHeight(355);
        facilityScroll.setPrefViewportWidth(900);

        // Service utilization
        GridPane utilizationGrid = new GridPane();

        utilizationGrid.setHgap(9);
        utilizationGrid.setVgap(10);

        ColumnConstraints nameColumn = new ColumnConstraints();
        nameColumn.setPercentWidth(34);

        ColumnConstraints barColumn = new ColumnConstraints();
        barColumn.setPercentWidth(48);
        barColumn.setHgrow(Priority.ALWAYS);

        ColumnConstraints valueColumn = new ColumnConstraints();
        valueColumn.setPercentWidth(18);

        utilizationGrid.getColumnConstraints().addAll(
                nameColumn, barColumn, valueColumn
        );

        String[] stationNames = {
                "Payment", "Washing", "Interior", "Waxing"
        };

        for (int i = 0; i < 4; i++) {

            Label name = new Label(stationNames[i]);
            name.setStyle("-fx-font-size: 13px;");

            bars[i] = new ProgressBar(0);
            bars[i].setMaxWidth(Double.MAX_VALUE);
            bars[i].setPrefWidth(145);
            bars[i].setStyle("-fx-accent: #0878D8;");

            utilizationLabels[i] = new Label("0.0%");
            utilizationLabels[i].setMinWidth(48);

            utilizationLabels[i].setStyle(
                    "-fx-font-size: 12px; -fx-font-weight: bold;"
            );

            utilizationGrid.add(name, 0, i);
            utilizationGrid.add(bars[i], 1, i);
            utilizationGrid.add(utilizationLabels[i], 2, i);
        }

        VBox utilization = panel(
                section("▰  Service Utilization"),
                utilizationGrid
        );

        packageLabel.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-text-fill: #183B60;" +
                        "-fx-line-spacing: 8px;"
        );

        packageLabel.setWrapText(true);
        packageLabel.setMinWidth(175);
        packageLabel.setPrefWidth(190);

        VBox packageLegend = new VBox(12, packageLabel);

        HBox packageContent = new HBox(
                12, packageChart, packageLegend
        );

        packageContent.setAlignment(Pos.CENTER_LEFT);

        VBox packages = panel(
                section("◷  Cars per Package"),
                packageContent
        );

        HBox analytics = new HBox(12, utilization, packages);

        HBox.setHgrow(utilization, Priority.ALWAYS);
        HBox.setHgrow(packages, Priority.ALWAYS);

        // Event log
        eventLog.setEditable(false);
        eventLog.setWrapText(false);
        eventLog.setPrefRowCount(5);
        eventLog.setMinHeight(115);
        eventLog.setMaxHeight(Double.MAX_VALUE);

        VBox.setVgrow(eventLog, Priority.ALWAYS);

        eventLog.setStyle(
                "-fx-font-family: 'Consolas'; -fx-font-size: 12px;"
        );

        VBox logPanel = panel(
                section("▤  Event Log"),
                eventLog
        );

        VBox centre = new VBox(12, facility, analytics, logPanel);

        HBox.setHgrow(centre, Priority.ALWAYS);
        VBox.setVgrow(logPanel, Priority.ALWAYS);

        // Right package prices
        GridPane priceGrid = new GridPane();

        priceGrid.setHgap(10);
        priceGrid.setVgap(0);
        priceGrid.setMaxWidth(Double.MAX_VALUE);

        ColumnConstraints priceNameColumn = new ColumnConstraints();
        priceNameColumn.setPercentWidth(65);

        ColumnConstraints priceValueColumn = new ColumnConstraints();
        priceValueColumn.setPercentWidth(35);

        priceGrid.getColumnConstraints().addAll(
                priceNameColumn, priceValueColumn
        );

        String[] names = {
                "Basic package",
                "Interior package",
                "Wax package"
        };

        String[] values = {
                "€8.00",
                "€12.00",
                "€16.00"
        };

        for (int i = 0; i < 3; i++) {

            Label name = new Label(names[i]);
            Label price = new Label(values[i]);

            name.setMaxWidth(Double.MAX_VALUE);
            name.setStyle("-fx-font-size: 14px;");

            price.setMaxWidth(Double.MAX_VALUE);
            price.setAlignment(Pos.CENTER_RIGHT);

            price.setStyle(
                    "-fx-font-size: 14px; -fx-font-weight: bold;"
            );

            name.setPadding(new Insets(12, 4, 12, 4));
            price.setPadding(new Insets(12, 4, 12, 4));

            if (i < 2) {

                name.setStyle(
                        name.getStyle() +
                                "-fx-border-color: transparent transparent #E1E8EF transparent;"
                );

                price.setStyle(
                        price.getStyle() +
                                "-fx-border-color: transparent transparent #E1E8EF transparent;"
                );
            }

            priceGrid.add(name, 0, i);
            priceGrid.add(price, 1, i);
        }

        VBox prices = panel(
                section("◆  Package Prices"),
                priceGrid
        );

        // Results panel
        results.setEditable(false);
        results.setWrapText(true);
        results.setPrefRowCount(13);
        results.setMinHeight(260);
        results.setMaxHeight(Double.MAX_VALUE);

        VBox.setVgrow(results, Priority.ALWAYS);

        results.setText(
                "Completed cars: 0\n" +
                        "Average waiting time: 0.00 min\n" +
                        "Average total time: 0.00 min\n" +
                        "Maximum queue length: 0"
        );

        VBox resultPanel = panel(
                section("▥  Results (Current Run)"),
                results
        );

        VBox.setVgrow(results, Priority.ALWAYS);
        VBox.setVgrow(resultPanel, Priority.ALWAYS);

        VBox right = new VBox(12, prices, resultPanel);

        right.setPrefWidth(330);
        right.setMinWidth(310);

        VBox.setVgrow(resultPanel, Priority.ALWAYS);

        // Main layout
        HBox main = new HBox(14, left, centre, right);

        HBox.setHgrow(centre, Priority.ALWAYS);
        VBox.setVgrow(main, Priority.ALWAYS);

        VBox root = new VBox(14, header, main);

        root.setPadding(new Insets(12));
        root.setStyle("-fx-background-color: #EEF4FA;");

        pauseButton.setDisable(true);
        saveButton.setDisable(true);

        Scene scene = new Scene(root, 1672, 940);

        stage.setTitle("Car Wash Simulation");
        stage.setMinWidth(1450);
        stage.setMinHeight(820);
        stage.setScene(scene);
        stage.show();
    }

    private Label pill(Label label) {

        label.setStyle(
                "-fx-background-color: #1B5489;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 10 15 10 15;" +
                        "-fx-background-radius: 9;"
        );

        return label;
    }

    private Label section(String text) {

        Label label = new Label(text);
        label.setMaxWidth(Double.MAX_VALUE);
        label.setPadding(new Insets(9));

        label.setStyle(
                "-fx-background-color: #123F70;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 15px;" +
                        "-fx-font-weight: bold;"
        );

        return label;
    }

    private VBox panel(javafx.scene.Node... nodes) {

        VBox box = new VBox(9);
        box.setPadding(new Insets(10));
        box.getChildren().addAll(nodes);

        box.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #C6D7E8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;"
        );

        return box;
    }

    private String buttonStyle(String color, int size) {

        return "-fx-background-color: " + color +
                "; -fx-text-fill: white; -fx-font-size: " +
                size + "px; -fx-font-weight: bold;" +
                " -fx-background-radius: 7; -fx-padding: 11;";
    }

    private void togglePause() {

        if (!paused) {

            controller.pauseSimulation();
            paused = true;

            pauseButton.setText("▶  Resume");
            statusLabel.setText("Paused");

            statusLabel.setStyle(
                    "-fx-background-color: #D99A19;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 18 10 18;" +
                            "-fx-background-radius: 9;"
            );

        } else {

            controller.resumeSimulation();
            paused = false;

            pauseButton.setText("Ⅱ  Pause");
            statusLabel.setText("Running");

            statusLabel.setStyle(
                    "-fx-background-color: #08A63B;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 18 10 18;" +
                            "-fx-background-radius: 9;"
            );
        }
    }

    public SimulationSettings readSettings() {
        return form.readSettings();
    }

    public void setRunning(boolean running) {

        form.setDisable(running);
        startButton.setDisable(running);

        if (running) {

            statusLabel.setText("Running");

            statusLabel.setStyle(
                    "-fx-background-color: #08A63B;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 18 10 18;" +
                            "-fx-background-radius: 9;"
            );
        }

        pauseButton.setDisable(!running);
        saveButton.setDisable(running);

        if (!running) {

            pauseButton.setText("Ⅱ  Pause");
            paused = false;
            statusLabel.setText("Finished");

            statusLabel.setStyle(
                    "-fx-background-color: #08A63B;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 18 10 18;" +
                            "-fx-background-radius: 9;"
            );
        }
    }

    public void showResults(String text) {
        results.setText(text);
    }

    public void showDelay(long delay) {

        currentDelay = delay;

        double speed = 300.0 / delay;

        speedLabel.setText(
                String.format("Simulation speed: %.1fx", speed)
        );
    }

    public void showSaveMessage(String text) {

        if (!text.isEmpty()) {
            eventLog.appendText(text + "\n");
        }
    }

    public File chooseResultsFile() {

        FileChooser chooser = new FileChooser();

        chooser.setTitle("Save simulation report");
        chooser.setInitialFileName("CarWashResults.txt");

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text files", "*.txt")
        );

        return chooser.showSaveDialog(results.getScene().getWindow());
    }

    public void draw(
            double time, int[] queues, boolean[] busy, int count) {

        display.draw(time, queues, busy, count);

        timeLabel.setText(
                "◷  Time: " + String.format("%.1f", time) + " min"
        );

        carsLabel.setText("🚘  Cars Finished: " + count);

        if (!paused) {

            statusLabel.setText("Running");

            statusLabel.setStyle(
                    "-fx-background-color: #08A63B;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 18 10 18;" +
                            "-fx-background-radius: 9;"
            );
        }
    }

    public void addEvent(double time, String message) {

        eventLog.appendText(
                String.format("%.3f    %s%n", time, message)
        );

        eventLog.positionCaret(eventLog.getText().length());
        eventLog.setScrollTop(Double.MAX_VALUE);
    }

    public void updateStatistics(
            double[] utilization, int[] packageCounts) {

        for (int i = 0; i < 4; i++) {

            double value = Math.max(
                    0, Math.min(100, utilization[i])
            );

            bars[i].setProgress(value / 100.0);

            utilizationLabels[i].setText(
                    String.format("%.1f%%", value)
            );
        }

        packageChart.setCounts(packageCounts);

        int basicPercent = 100;
        int interiorPercent = 30;
        int waxPercent = 30;

        try {

            SimulationSettings s = form.readSettings();

            basicPercent = 100 -
                    s.getInteriorPercent() -
                    s.getWaxPercent();

            interiorPercent = s.getInteriorPercent();
            waxPercent = s.getWaxPercent();

        } catch (IllegalArgumentException ignored) {
        }

        packageLabel.setText(
                "● Basic (" + basicPercent + "%)   " +
                        packageCounts[0] + " cars\n" +
                        "● Interior (" + interiorPercent + "%)   " +
                        packageCounts[1] + " cars\n" +
                        "● Wax (" + waxPercent + "%)   " +
                        packageCounts[2] + " cars"
        );
    }

    public void resetDisplay() {

        display.draw(0, new int[4], new boolean[4], 0);

        timeLabel.setText("◷  Time: 0.0 min");
        carsLabel.setText("🚘  Cars Finished: 0");
        statusLabel.setText("Ready");

        eventLog.clear();

        results.setText(
                "Completed cars: 0\n" +
                        "Average waiting time: 0.00 min\n" +
                        "Average total time: 0.00 min\n" +
                        "Maximum queue length: 0"
        );

        for (int i = 0; i < 4; i++) {
            bars[i].setProgress(0);
            utilizationLabels[i].setText("0.0%");
        }

        packageChart.setCounts(new int[]{0, 0, 0});

        packageLabel.setText(
                "● Basic   0 cars\n" +
                        "● Interior   0 cars\n" +
                        "● Wax   0 cars"
        );

        paused = false;

        pauseButton.setText("Ⅱ  Pause");
        pauseButton.setDisable(true);
        saveButton.setDisable(true);
        startButton.setDisable(false);

        form.setDisable(false);
    }
}