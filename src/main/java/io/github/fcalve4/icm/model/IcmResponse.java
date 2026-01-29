package io.github.fcalve4.icm.model;

// -------------------------------------------------------------------------
/**
 *  Write a one-sentence summary of your class here.
 *  Follow it with additional details about its purpose, what abstraction
 *  it represents, and how to use it.
 * 
 *  @author fredd
 *  @version Jan 26, 2026
 */
public class IcmResponse {
    private double[] equities;

    public IcmResponse(double[] equities) {
        this.equities = equities;
    }

    public double[] getEquities() { return this.equities; }
}

