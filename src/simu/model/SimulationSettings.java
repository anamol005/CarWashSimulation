package simu.model;

public class SimulationSettings {
    private double endTime;
    private double arrivalMin;
    private double arrivalMax;
    private double[] serviceMin = new double[4];
    private double[] serviceMax = new double[4];
    private int interiorPercent;
    private int waxPercent;

    public void setEndTime(double endTime) {
        this.endTime = endTime;
    }

    public double getEndTime() {
        return endTime;
    }

    public void setArrival(double min, double max) {
        arrivalMin = min;
        arrivalMax = max;
    }

    public double getArrivalMin() {
        return arrivalMin;
    }

    public double getArrivalMax() {
        return arrivalMax;
    }

    public void setService(int point, double min, double max) {
        serviceMin[point] = min;
        serviceMax[point] = max;
    }

    public double getServiceMin(int point) {
        return serviceMin[point];
    }

    public double getServiceMax(int point) {
        return serviceMax[point];
    }

    public void setPackages(int interiorPercent, int waxPercent) {
        this.interiorPercent = interiorPercent;
        this.waxPercent = waxPercent;
    }

    public int getInteriorPercent() {
        return interiorPercent;
    }

    public int getWaxPercent() {
        return waxPercent;
    }
}