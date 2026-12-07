package simu.framework;

public abstract class Engine extends Thread {
    protected Clock clock = Clock.getInstance();
    protected EventList events = new EventList();

    public void run() {
        clock.setTime(0);
        initialize();

        while (!events.isEmpty()) {
            clock.setTime(events.getNextTime());

            while (!events.isEmpty()
                    && events.getNextTime() == clock.getTime()) {
                Event e = events.removeEvent();
                executeEvent(e);
            }

            executeCEvents();
        }

        printResults();
    }

    protected abstract void initialize();

    protected abstract void executeEvent(Event e);

    protected abstract void executeCEvents();

    protected abstract void printResults();
}