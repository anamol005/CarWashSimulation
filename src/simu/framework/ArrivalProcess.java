package simu.framework;

import simu.model.EventType;

/** Schedules arrivals using a uniform interval in simulation minutes. */
public class ArrivalProcess {
    /** Minimum positive arrival interval in minutes. */
    private double min;
    /** Maximum arrival interval, at least the minimum. */
    private double max;
    /** Type assigned to the generated arrival events. */
    private EventType type;

    /** Creates an arrival process using positive min and max intervals and an event type. */
    public ArrivalProcess(double min, double max, EventType type) {
        this.min = min;
        this.max = max;
        this.type = type;
    }

    /** Schedules the next arrival only if its time is at most endTime. */
    public void generateNext(EventList events, double endTime) {
        double interval = min + Math.random() * (max - min);
        double time = Clock.getInstance().getTime() + interval;

        if (time <= endTime) {
            events.addEvent(new Event(time, type));
        }
    }
}
