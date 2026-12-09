class Solution {
    public int numOfSubarrays(int[] nums, int k, int threshold) {
        int cnt = 0;
        int sum = 0;
        int l = 0;
        int minsum = Integer.MIN_VALUE;

        for(int i = 0;i<k;i++){
            sum = nums[i] + sum;
        }
        if(sum/k >= threshold){
            cnt++;
        }
        for(int r = k;r < nums.length; r++){
            sum = sum + nums[r];
            sum = sum - nums[l];
            if(sum/k >= threshold){
                cnt ++;
            }
            l++;
        }
        return cnt;
    }
}