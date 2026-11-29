class Solution {

    public int numSubarraysWithSum(int[] nums, int goal) {

        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    public int atMost(int[] nums, int goal) {

        if (goal < 0)
            return 0;

        int l = 0;
        int sum = 0;
        int cnt = 0;

        for (int r = 0; r < nums.length; r++) {

            sum = sum + nums[r];

            while (sum > goal) {
                sum = sum - nums[l];
                l++;
            }

            cnt = cnt + (r - l + 1);
        }

        return cnt;
    }
}