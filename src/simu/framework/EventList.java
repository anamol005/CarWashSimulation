package simu.framework;

import java.util.PriorityQueue;

/** Keeps scheduled events ordered by their simulation time. */
public class EventList {
    /** Priority queue whose next item has the earliest event time. */
    private PriorityQueue<Event> events = new PriorityQueue<>();

    /** Adds the supplied event to the chronological priority queue. */
    public void addEvent(Event e) {
        events.add(e);
    }

    /** Removes the earliest event, or returns null when no events remain. */
    public Event removeEvent() {
        return events.poll();
    }

    /** Returns the earliest event time. The list must contain an event. */
    public double getNextTime() {
        return events.peek().getTime();
    }

    /** Returns true when no scheduled events remain. */
    public boolean isEmpty() {
        return events.isEmpty();
    }
}
