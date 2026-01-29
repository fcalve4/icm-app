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
public class IcmRequest {
    private int[] stacks;
    private int[] payouts;
    
    public IcmRequest(int[] stacks, int[] payouts) {
        this.stacks = stacks;
        this.payouts = payouts;
    }

    public int[] getStacks() { return this.stacks; }
    public int[] getPayouts() { return this.payouts; }
}

