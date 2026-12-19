
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] = 1;

            if (i > 0 && nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 1; i >= 0; i--) {
            right[i] = 1;

            if (i < n - 1 && nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {

            // Replace current element
            int l = 0;
            int r = 0;

            if (i > 0) {
                l = left[i - 1];
            }

            if (i < n - 1) {
                r = right[i + 1];
            }

            // Join both sides if possible
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans, l + r + 1);
            }

            // Extend from left or right
            ans = Math.max(ans, l + 1);
            ans = Math.max(ans, r + 1);

            // Without replacement
            ans = Math.max(ans, left[i]);
        }

        return ans;
    }
}
