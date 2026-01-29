package io.github.fcalve4.icm.calculator;

import io.github.fcalve4.icm.model.IcmRequest;
import io.github.fcalve4.icm.model.IcmResponse;

//-------------------------------------------------------------------------
/**
* ICM Calculator. Computes each player's expected equity share of a tournament
* prize pool using the Independent Chip Model (ICM)
* 
* @author fcalve4
* @version Sep 1, 2025
*/
public class ICMCalculator {


 // ----------------------------------------------------------
 /**
  * Create a new ICMCalculator
  */
 public ICMCalculator() {

 }
 
 /**
  * Recursive function that calculates a player's ICM equity 
  * @param total Total chips in play
  * @param stack Player's chip stack 
  * @param playerIndex Index of player in stacks array
  * @param payoutIndex Current payout "payoutIndex"
  * @return The ICM equity for player
  */
 public double getEquity(int total, int stack, int playerIndex, int payoutIndex, int[] stacks, int[] payouts) {
     
     double equity = ((double) stack / total) * payouts[payoutIndex];
     
     if (payoutIndex + 1 < payouts.length) {
         for (int i=0; i < stacks.length; i++) {
             if (i != playerIndex) {
                 int currentStack = stacks[i];
                 stacks[i] = 0; // act as if this player busted
                 equity += ((double) currentStack / total) * getEquity((total - currentStack), stack, playerIndex, (payoutIndex + 1), stacks, payouts);
                 stacks[i] = currentStack; // Add "busted" player stack back in
             }
         }
     }
     
     return equity;
 }
 
 
  /**
  * Main calculator function that calls getEquity() on all players
  * @return Double array of equities of players in stack order 
  */
 public IcmResponse calculate(IcmRequest request) {
     
     int[] stacks = request.getStacks();
     int[] payouts = request.getPayouts();

     int totalChips = 0;   
     for (int stack : stacks) {
         totalChips += stack;
     }
    
     double[] finalEquities = new double[stacks.length];
     
     for (int i=0; i < stacks.length; i++) {
         int payoutIndex = 0;
         finalEquities[i] = getEquity(totalChips, stacks[i], i, payoutIndex, stacks, payouts);
     }
     
     return new IcmResponse(finalEquities);
 }



}
