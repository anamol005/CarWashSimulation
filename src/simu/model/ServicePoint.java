package simu.model;

import java.util.LinkedList;
import simu.framework.Clock;
import simu.framework.Event;
import simu.framework.EventList;

public class ServicePoint {
    private LinkedList<Customer> queue = new LinkedList<>();
    private Customer current;
    private double min;
    private double max;
    private EventType type;
    private EventList events;

    private double serviceStart;
    private double totalWait;
    private double busyTime;
    private int count;
    private int maxQueue;

    public ServicePoint(double min, double max,
                        EventType type, EventList events) {
        this.min = min;
        this.max = max;
        this.type = type;
        this.events = events;
    }

    public void addToQueue(Customer c) {
        c.setQueueTime(Clock.getInstance().getTime());
        queue.addFirst(c);

        if (queue.size() > maxQueue) {
            maxQueue = queue.size();
        }
    }

    public boolean isBusy() {
        return current != null;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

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

    public Customer endService() {
        Customer c = current;

        totalWait = totalWait + serviceStart - c.getQueueTime();
        busyTime = busyTime + Clock.getInstance().getTime() - serviceStart;
        count++;

        current = null;
        return c;
    }

    public double getAverageWait() {
        if (count == 0) {
            return 0;
        }

        return totalWait / count;
    }

    public double getAverageService() {
        if (count == 0) {
            return 0;
        }

        return busyTime / count;
    }

    public double getAverageResponse() {
        return getAverageWait() + getAverageService();
    }

    public double getUtilization(double time) {
        if (time == 0) {
            return 0;
        }

        return busyTime / time;
    }

    public double getThroughput(double time) {
        if (time == 0) {
            return 0;
        }

        return count / time;
    }

    public void printResults(String name, double time) {
        System.out.println(name);
        System.out.println("Cars served: " + count);
        System.out.println("Average waiting time: " + getAverageWait());
        System.out.println("Average service time: " + getAverageService());
        System.out.println("Average response time: " + getAverageResponse());
        System.out.println("Utilization: " + getUtilization(time) * 100 + "%");
        System.out.println("Throughput: " + getThroughput(time) + " cars/min");
        System.out.println("Maximum queue length: " + maxQueue);
    }
}