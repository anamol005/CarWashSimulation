package simu.framework;

import simu.model.EventType;

/** Stores the time and type of a scheduled event. */
public class Event implements Comparable<Event> {
    /** Simulation time when the event occurs. */
    private double time;
    /** The arrival or service completion represented by this event. */
    private EventType type;

    /** Creates an event using its simulation time and event type. */
    public Event(double time, EventType type) {
        this.time = time;
        this.type = type;
    }

    /** Returns the scheduled event time in simulation minutes. */
    public double getTime() {
        return time;
    }

    /** Returns the type of this event. */
    public EventType getType() {
        return type;
    }

    /** Returns negative, zero, or positive for earlier, equal, or later event times. */
    public int compareTo(Event e) {
        if (time == e.time) {
            return 0;
        } else if (time > e.time) {
            return 1;
        } else {
            return -1;
        }
    }
}
