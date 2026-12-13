package simu.model;

/** Stores validated inputs with service points ordered payment, wash, interior, wax. */
public class SimulationSettings {
    /** Last simulation time at which a car may arrive. */
    private double endTime;
    /** Minimum positive arrival interval in minutes. */
    private double arrivalMin;
    /** Maximum arrival interval in minutes. */
    private double arrivalMax;
    /** Minimum times ordered payment, washing, interior cleaning, and waxing. */
    private double[] serviceMin = new double[4];
    /** Maximum times in the same order as serviceMin. */
    private double[] serviceMax = new double[4];
    /** Percentage probability of selecting the interior package. */
    private int interiorPercent;
    /** Percentage probability of selecting the wax package. */
    private int waxPercent;

    /** Sets the last allowed arrival time in minutes. */
    public void setEndTime(double endTime) {
        this.endTime = endTime;
    }

    /** Returns the last allowed arrival time in minutes. */
    public double getEndTime() {
        return endTime;
    }

    /** Stores the validated positive minimum and maximum arrival intervals. */
    public void setArrival(double min, double max) {
        arrivalMin = min;
        arrivalMax = max;
    }

    /** Returns the minimum arrival interval in minutes. */
    public double getArrivalMin() {
        return arrivalMin;
    }

    /** Returns the maximum arrival interval in minutes. */
    public double getArrivalMax() {
        return arrivalMax;
    }

    /** Stores min and max times for point 0 payment, 1 wash, 2 interior, or 3 wax. */
    public void setService(int point, double min, double max) {
        serviceMin[point] = min;
        serviceMax[point] = max;
    }

    /** Returns the minimum time for the supplied service point index from 0 to 3. */
    public double getServiceMin(int point) {
        return serviceMin[point];
    }

    /** Returns the maximum time for the supplied service point index from 0 to 3. */
    public double getServiceMax(int point) {
        return serviceMax[point];
    }

    /** Stores validated percentages with a combined total of at most 100. */
    public void setPackages(int interiorPercent, int waxPercent) {
        this.interiorPercent = interiorPercent;
        this.waxPercent = waxPercent;
    }

    /** Returns the interior package percentage. */
    public int getInteriorPercent() {
        return interiorPercent;
    }

    /** Returns the wax package percentage. */
    public int getWaxPercent() {
        return waxPercent;
    }
}
