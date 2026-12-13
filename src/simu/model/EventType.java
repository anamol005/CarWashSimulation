package simu.model;

/** Defines arrivals and service completion events in the car wash. */
public enum EventType {
    /** A car arrives at the payment queue. */
    ARRIVAL,
    /** A car finishes paying. */
    PAYMENT_END,
    /** A car finishes exterior washing. */
    WASH_END,
    /** A car finishes interior cleaning. */
    INTERIOR_END,
    /** A car finishes waxing. */
    WAX_END
}
