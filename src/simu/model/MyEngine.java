package simu.model;

import simu.framework.ArrivalProcess;
import simu.framework.Engine;
import simu.framework.Event;

public class MyEngine extends Engine {
    private SimulationSettings settings;
    private ArrivalProcess arrivals;
    private ServicePoint payment;
    private ServicePoint washing;
    private ServicePoint interior;
    private ServicePoint waxing;
    private int count;
    private double totalTime;

    public MyEngine(SimulationSettings settings) {
        this.settings = settings;
    }

    protected void initialize() {
        arrivals = new ArrivalProcess(
                settings.getArrivalMin(),
                settings.getArrivalMax(),
                EventType.ARRIVAL);

        payment = new ServicePoint(
                settings.getServiceMin(0), settings.getServiceMax(0),
                EventType.PAYMENT_END, events);

        washing = new ServicePoint(
                settings.getServiceMin(1), settings.getServiceMax(1),
                EventType.WASH_END, events);

        interior = new ServicePoint(
                settings.getServiceMin(2), settings.getServiceMax(2),
                EventType.INTERIOR_END, events);

        waxing = new ServicePoint(
                settings.getServiceMin(3), settings.getServiceMax(3),
                EventType.WAX_END, events);

        arrivals.generateNext(events, settings.getEndTime());
    }

    protected void executeEvent(Event e) {
        Customer c;

        switch (e.getType()) {
            case ARRIVAL:
                c = new Customer(choosePackage());
                payment.addToQueue(c);
                arrivals.generateNext(events, settings.getEndTime());
                break;

            case PAYMENT_END:
                c = payment.endService();
                washing.addToQueue(c);
                break;

            case WASH_END:
                c = washing.endService();

                if (c.getPackageType() == 2) {
                    interior.addToQueue(c);
                } else if (c.getPackageType() == 3) {
                    waxing.addToQueue(c);
                } else {
                    finish(c);
                }
                break;

            case INTERIOR_END:
                c = interior.endService();
                finish(c);
                break;

            case WAX_END:
                c = waxing.endService();
                finish(c);
                break;
        }
    }

    private int choosePackage() {
        int num = (int) (Math.random() * 100);

        if (num < settings.getInteriorPercent()) {
            return 2;
        } else if (num < settings.getInteriorPercent()
                + settings.getWaxPercent()) {
            return 3;
        }

        return 1;
    }

    protected void executeCEvents() {
        payment.startService();
        washing.startService();
        interior.startService();
        waxing.startService();
    }

    private void finish(Customer c) {
        totalTime = totalTime + clock.getTime() - c.getStartTime();
        count++;
    }

    protected void printResults() {
        double time = clock.getTime();

        System.out.println("\nSimulation results");
        System.out.println("Cars finished: " + count);
        System.out.println("Simulation ended at: " + time);

        if (count > 0) {
            System.out.println("Average total time: " + totalTime / count);
        }

        payment.printResults("Payment", time);
        washing.printResults("Washing", time);
        interior.printResults("Interior cleaning", time);
        waxing.printResults("Waxing", time);
    }
}