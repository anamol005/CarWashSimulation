package simu.model;

import simu.framework.Clock;

public class Customer {
    private static int nextId = 1;
    private int id;
    private double startTime;
    private double queueTime;
    private int packageType;

    public Customer(int packageType) {
        id = nextId;
        nextId++;
        startTime = Clock.getInstance().getTime();
        this.packageType = packageType;
    }

    public int getId() {
        return id;
    }

    public double getStartTime() {
        return startTime;
    }

    public int getPackageType() {
        return packageType;
    }

    public double getQueueTime() {
        return queueTime;
    }

    public void setQueueTime(double queueTime) {
        this.queueTime = queueTime;
    }
}