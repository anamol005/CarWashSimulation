
package simu.model;

import java.util.Locale;
import simu.framework.ArrivalProcess;
import simu.framework.Engine;
import simu.framework.Event;
import simu.framework.SimulationListener;

/** Routes cars through payment, washing, and their optional service. */
public class MyEngine extends Engine {
    /** Input settings for this run. */
    private SimulationSettings settings;
    /** Receives updates, or is null for console output. */
    private SimulationListener listener;
    /** Schedules new car arrivals. */
    private ArrivalProcess arrivals;
    /** Service points ordered payment, washing, interior cleaning, and waxing. */
    private ServicePoint[] points = new ServicePoint[4];
    /** Number of cars that have left the car wash. */
    private int count;
    /** Sum of completed cars' total times in the system. */
    private double totalTime;
    /** Number of cars in each package. */
    private int[] packageCounts = new int[3];

    /** Creates an engine for console simulation. */
    public MyEngine(SimulationSettings settings) {
        this.settings = settings;
    }

    /** Creates an engine for JavaFX simulation. */
    public MyEngine(SimulationSettings settings, SimulationListener listener) {
        this.settings = settings;
        this.listener = listener;
    }

    /** Creates all four service points and schedules the first arrival. */
    protected void initialize() {
        arrivals = new ArrivalProcess(
                settings.getArrivalMin(),
                settings.getArrivalMax(),
                EventType.ARRIVAL);

        EventType[] types = {
                EventType.PAYMENT_END, EventType.WASH_END,
                EventType.INTERIOR_END, EventType.WAX_END
        };

        for (int i = 0; i < points.length; i++) {
            points[i] = new ServicePoint(
                    settings.getServiceMin(i), settings.getServiceMax(i),
                    types[i], events);
        }

        arrivals.generateNext(events, settings.getEndTime());
        log("Simulation started.");
    }

    /** Processes an arrival or routes a car after a service completion. */
    protected void executeEvent(Event e) {
        Customer c;

        switch (e.getType()) {
            case ARRIVAL:
                c = new Customer(choosePackage());
                points[0].addToQueue(c);
                packageCounts[c.getPackageType() - 1]++;
                log("Car #" + c.getId() + " arrived (" + packageName(c) + ").");
                arrivals.generateNext(events, settings.getEndTime());
                break;

            case PAYMENT_END:
                c = points[0].endService();
                log("Car #" + c.getId() + " finished Payment and joined Washing.");
                points[1].addToQueue(c);
                break;

            case WASH_END:
                c = points[1].endService();
                log("Car #" + c.getId() + " finished Washing.");

                if (c.getPackageType() == 2) {
                    points[2].addToQueue(c);
                } else if (c.getPackageType() == 3) {
                    points[3].addToQueue(c);
                } else {
                    finish(c);
                }
                break;

            case INTERIOR_END:
                c = points[2].endService();
                log("Car #" + c.getId() + " finished Interior Cleaning.");
                finish(c);
                break;

            case WAX_END:
                c = points[3].endService();
                log("Car #" + c.getId() + " finished Waxing.");
                finish(c);
                break;
        }
    }

    /** Chooses a package using the configured percentages. */
    private int choosePackage() {
        int num = (int) (Math.random() * 100);

        if (num < settings.getInteriorPercent()) {
            return 2;
        } else if (num < settings.getInteriorPercent()
                + settings.getWaxPercent()) {
            return 3;
        }

        return 1;
    }

    /** Starts service at each point if a car is waiting. */
    protected void executeCEvents() {
        for (int i = 0; i < points.length; i++) {
            points[i].startService();
        }
    }

    /** Sends the latest simulation state to the JavaFX window. */
    protected void updateView() {
        if (listener == null) {
            return;
        }

        int[] queues = new int[4];
        boolean[] busy = new boolean[4];

        for (int i = 0; i < points.length; i++) {
            queues[i] = points[i].getQueueSize();
            busy[i] = points[i].isBusy();
        }

        listener.updated(clock.getTime(), queues, busy, count);

        double[] utilization = new double[4];

        for (int i = 0; i < points.length; i++) {
            utilization[i] =
                    points[i].getUtilization(clock.getTime()) * 100;
        }

        listener.statistics(utilization, packageCounts.clone());
    }

    /** Adds a message to the event log. */
    private void log(String message) {
        if (listener != null) {
            listener.eventMessage(clock.getTime(), message);
        }
    }

    /** Returns the package name of a car. */
    private String packageName(Customer c) {
        if (c.getPackageType() == 2) {
            return "Interior";
        } else if (c.getPackageType() == 3) {
            return "Wax";
        }

        return "Basic";
    }

    /** Records a car that leaves the car wash. */
    private void finish(Customer c) {
        totalTime = totalTime + clock.getTime() - c.getStartTime();
        count++;
    }

    /** Builds and displays the final simulation results. */
    protected void printResults() {
        double time = clock.getTime();

        String results = "Cars finished: " + count
                + "\nSimulation ended at: "
                + String.format(Locale.US, "%.2f", time) + " minutes\n";

        if (count > 0) {
            results += "Average total time: "
                    + String.format(Locale.US, "%.2f", totalTime / count)
                    + " minutes\n";
        }

        String[] names = {
                "Payment", "Washing", "Interior cleaning", "Waxing"
        };

        for (int i = 0; i < points.length; i++) {
            results += points[i].getResults(names[i], time);
        }

        if (listener == null) {
            System.out.print(results);
        } else {
            listener.finished(results);
        }
    }
}
