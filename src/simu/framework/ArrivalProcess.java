package simu.framework;

import simu.model.EventType;

public class ArrivalProcess {
    private double min;
    private double max;
    private EventType type;

    public ArrivalProcess(double min, double max, EventType type) {
        this.min = min;
        this.max = max;
        this.type = type;
    }

    public void generateNext(EventList events, double endTime) {
        double interval = min + Math.random() * (max - min);
        double time = Clock.getInstance().getTime() + interval;

        if (time <= endTime) {
            events.addEvent(new Event(time, type));
        }
    }
}