
class Solution {
    public int firstStableIndex(int[] nums, int k) {

        int n = nums.length;

        // Store suffix minimum
        int[] right = new int[n];

        right[n - 1] = nums[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            right[i] = Math.min(right[i + 1], nums[i]);
        }

        // Calculate prefix maximum
        int left = 0;

        for (int i = 0; i < n; i++) {

            left = Math.max(left, nums[i]);

            int score = left - right[i];

            if (score <= k) {
                return i;
            }
        }

        return -1;
    }
}