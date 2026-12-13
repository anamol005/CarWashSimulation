package simu.framework;

/** Keeps the shared simulation time in minutes using the Singleton pattern. */
public class Clock {
    /** The single shared clock instance. */
    private static Clock instance;
    /** Current simulation time in minutes. */
    private double time;

    /** Creates the shared clock starting at zero. */
    private Clock() {
        time = 0;
    }

    /** Returns the shared clock, creating it on its first request. */
    public static Clock getInstance() {
        if (instance == null) {
            instance = new Clock();
        }
        return instance;
    }

    /** Returns the current simulation time in minutes. */
    public double getTime() {
        return time;
    }

    /** Sets the simulation time to the supplied number of minutes. */
    public void setTime(double time) {
        this.time = time;
    }
}
