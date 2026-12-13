class Solution {
    public long maxProduct(int[] nums) {
        int maxi = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int num : nums) {
            int absVal = Math.abs(num);
            if (absVal > maxi) {
                secondMax = maxi;
                maxi = absVal;
            } else if (absVal <= maxi && absVal > secondMax) {
                secondMax = absVal;
            }
        }


        return (long) maxi * secondMax * 100000;
    }
}