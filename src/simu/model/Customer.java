package simu.model;

import simu.framework.Clock;

/** Represents a car and records its arrival and current queue entry times. */
public class Customer {
    /** ID assigned to the next car, continuing across runs in this application. */
    private static int nextId = 1;
    /** ID assigned to this car. */
    private int id;
    /** Time this car entered the car wash. */
    private double startTime;
    /** Time this car joined its current service queue. */
    private double queueTime;
    /** Package number, with 1 basic, 2 interior, and 3 wax. */
    private int packageType;

    /** Creates a car with the chosen package and the current simulation arrival time. */
    public Customer(int packageType) {
        id = nextId;
        nextId++;
        startTime = Clock.getInstance().getTime();
        this.packageType = packageType;
    }

    /** Returns this car's ID. */
    public int getId() {
        return id;
    }

    /** Returns the time this car entered the car wash. */
    public double getStartTime() {
        return startTime;
    }

    /** Returns 1 for basic, 2 for interior, or 3 for wax. */
    public int getPackageType() {
        return packageType;
    }

    /** Returns the time this car joined its current queue. */
    public double getQueueTime() {
        return queueTime;
    }

    /** Records the supplied time when this car joins another queue. */
    public void setQueueTime(double queueTime) {
        this.queueTime = queueTime;
    }
}
