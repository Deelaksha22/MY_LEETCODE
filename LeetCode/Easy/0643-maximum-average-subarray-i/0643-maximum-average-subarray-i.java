class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l = 0;
        double maxavg = Integer.MIN_VALUE;
        double sum = 0;
        for(int i = 0;i < k;i++){
            sum = sum + nums[i];
        }

        maxavg = Math.max(maxavg, sum/k);

        for(int r = k;r<nums.length;r++){
            sum = sum + nums[r];
            sum = sum - nums[l];
            maxavg = Math.max(maxavg, sum / k);
            l++;
        }
        return maxavg;
    }
}