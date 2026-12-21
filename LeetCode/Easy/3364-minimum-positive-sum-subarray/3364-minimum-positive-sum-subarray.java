class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {

        int n = nums.size();
        int minSum = Integer.MAX_VALUE;

        // Try every starting index
        for (int i = 0; i < n; i++) {

            int sum = 0;

            // Try different subarray lengths
            for (int j = i; j < n && j < i + r; j++) {

                sum += nums.get(j);

                int length = j - i + 1;

                if (length >= l && sum > 0) {
                    minSum = Math.min(minSum, sum);
                }
            }
        }

        if (minSum == Integer.MAX_VALUE) {
            return -1;
        }

        return minSum;
    }
}