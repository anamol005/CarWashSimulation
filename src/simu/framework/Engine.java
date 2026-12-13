package simu.framework;

/** Runs the three simulation phases in a separate thread. */
public abstract class Engine extends Thread {
    /** Shared simulation clock. */
    protected Clock clock = Clock.getInstance();
    /** Future events awaiting processing. */
    protected EventList events = new EventList();

    /** Display delay in milliseconds, shared with the JavaFX thread. */
    private volatile long delay = 300;
    private boolean paused;

    /** Sets the nonnegative real-time display delay in milliseconds. */
    public void setDelay(long delay) {
        this.delay = delay;
    }

    /** Pauses the simulation thread. */
    public synchronized void pauseSimulation() {
        paused = true;
    }

    /** Resumes the simulation thread. */
    public synchronized void resumeSimulation() {
        paused = false;
        notifyAll();
    }

    private synchronized void waitIfPaused() throws InterruptedException {
        while (paused) {
            wait();
        }
    }

    /** Processes each event time, then starts eligible services and updates the display. */
    public void run() {
        clock.setTime(0);
        initialize();
        updateView();

        while (!events.isEmpty()) {
            try {
                waitIfPaused();
            } catch (InterruptedException e) {
                return;
            }
            if (isInterrupted()) {
                return;
            }
            clock.setTime(events.getNextTime());

            while (!events.isEmpty()
                    && events.getNextTime() == clock.getTime()) {
                Event e = events.removeEvent();
                executeEvent(e);
            }

            executeCEvents();
            updateView();

            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                return;
            }
        }

        printResults();
    }

    /** Creates the model and schedules its initial arrival. */
    protected abstract void initialize();

    /** Processes the supplied event in the B-phase. */
    protected abstract void executeEvent(Event e);

    /** Starts services whose queue and availability conditions are met. */
    protected abstract void executeCEvents();

    /** Sends a snapshot of the model to the display listener. */
    protected abstract void updateView();

    /** Delivers the final measurements after the event list becomes empty. */
    protected abstract void printResults();
}
