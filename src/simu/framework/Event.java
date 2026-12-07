package simu.framework;

import simu.model.EventType;

public class Event implements Comparable<Event> {
    private double time;
    private EventType type;

    public Event(double time, EventType type) {
        this.time = time;
        this.type = type;
    }

    public double getTime() {
        return time;
    }

    public EventType getType() {
        return type;
    }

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