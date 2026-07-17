class Solution {
    public double angleClock(int hour, int minutes) {
        double bigHand = 6.0 * minutes;
        double smallHand = 30.0 * ( hour % 12) + 0.5*minutes;
        double diff = Math.abs(smallHand - bigHand);
        return Math.min(diff,360-diff);
    }
}