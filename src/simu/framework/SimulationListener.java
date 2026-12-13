package simu.framework;

/** Receives simulation snapshots, events, and completed results. */
public interface SimulationListener {
    void updated(double time, int[] queues, boolean[] busy, int count);
    void finished(String results);

    default void eventMessage(double time, String message) {
    }

    default void statistics(double[] utilization, int[] packageCounts) {
    }
}
