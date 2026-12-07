package simu.framework;

import java.util.PriorityQueue;

public class EventList {
    private PriorityQueue<Event> events = new PriorityQueue<>();

    public void addEvent(Event e) {
        events.add(e);
    }

    public Event removeEvent() {
        return events.poll();
    }

    public double getNextTime() {
        return events.peek().getTime();
    }

    public boolean isEmpty() {
        return events.isEmpty();
    }
}