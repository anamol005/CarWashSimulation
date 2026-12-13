
package simu.model;

import java.util.LinkedList;
import java.util.Locale;
import simu.framework.Clock;
import simu.framework.Event;
import simu.framework.EventList;

/** Serves one car at a time from a FIFO queue and records measurements. */
public class ServicePoint {
    /** Waiting cars, added at the front and served from the back. */
    private LinkedList<Customer> queue = new LinkedList<>();
    /** Car receiving service, or null while the point is free. */
    private Customer current;
    /** Minimum positive service time in minutes. */
    private double min;
    /** Maximum service time, at least the minimum. */
    private double max;
    /** Event type used when this service finishes. */
    private EventType type;
    /** Event list receiving this point's completion events. */
    private EventList events;

    /** Time the current car began receiving service. */
    private double serviceStart;
    /** Sum of waiting times for cars that completed this service. */
    private double totalWait;
    /** Sum of service durations for completed services. */
    private double busyTime;
    /** Number of cars that completed this service. */
    private int count;
    /** Largest queue size recorded. */
    private int maxQueue;

    /** Creates a service point. */
    public ServicePoint(double min, double max,
                        EventType type, EventList events) {
        this.min = min;
        this.max = max;
        this.type = type;
        this.events = events;
    }

    /** Adds a car to the waiting queue. */
    public void addToQueue(Customer c) {
        c.setQueueTime(Clock.getInstance().getTime());
        queue.addFirst(c);

        if (queue.size() > maxQueue) {
            maxQueue = queue.size();
        }
    }

    /** Returns the number of waiting cars. */
    public int getQueueSize() {
        return queue.size();
    }

    /** Checks whether this point is busy. */
    public boolean isBusy() {
        return current != null;
    }

    /** Checks whether the queue is empty. */
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    /** Starts service for the next waiting car. */
    public void startService() {
        if (isBusy() || isEmpty()) {
            return;
        }

        current = queue.removeLast();
        serviceStart = Clock.getInstance().getTime();

        double serviceTime = min + Math.random() * (max - min);
        double endTime = serviceStart + serviceTime;

        events.addEvent(new Event(endTime, type));
    }

    /** Ends service and records the measurements. */
    public Customer endService() {
        Customer c = current;

        totalWait = totalWait + serviceStart - c.getQueueTime();
        busyTime = busyTime + Clock.getInstance().getTime() - serviceStart;
        count++;

        current = null;
        return c;
    }

    /** Returns average waiting time. */
    public double getAverageWait() {
        if (count == 0) {
            return 0;
        }

        return totalWait / count;
    }

    /** Returns average service time. */
    public double getAverageService() {
        if (count == 0) {
            return 0;
        }

        return busyTime / count;
    }

    /** Returns average response time. */
    public double getAverageResponse() {
        return getAverageWait() + getAverageService();
    }

    /** Returns utilization as a percentage. */
    public double getUtilization(double time) {
        if (time == 0) {
            return 0;
        }

        return busyTime / time;
    }

    /** Returns throughput in cars per minute. */
    public double getThroughput(double time) {
        if (time == 0) {
            return 0;
        }

        return count / time;
    }

    /** Returns the service point's final measurements. */
    public String getResults(String name, double time) {
        return "\n" + name
                + "\nCars served: " + count
                + "\nAverage waiting time: "
                + String.format(Locale.US, "%.2f", getAverageWait()) + " min"
                + "\nAverage service time: "
                + String.format(Locale.US, "%.2f", getAverageService()) + " min"
                + "\nAverage response time: "
                + String.format(Locale.US, "%.2f", getAverageResponse()) + " min"
                + "\nUtilization: "
                + String.format(Locale.US, "%.2f", getUtilization(time) * 100) + "%"
                + "\nThroughput: "
                + String.format(Locale.US, "%.4f", getThroughput(time)) + " cars/min"
                + "\nMaximum queue length: " + maxQueue + "\n";
    }

    /** Prints the service point's final measurements. */
    public void printResults(String name, double time) {
        System.out.print(getResults(name, time));
    }
}
