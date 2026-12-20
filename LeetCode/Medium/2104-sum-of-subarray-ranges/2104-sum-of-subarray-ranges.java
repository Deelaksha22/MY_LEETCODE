class Solution {

    public long subArrayRanges(int[] nums) {

        long maxSum = sumMax(nums);
        long minSum = sumMin(nums);

        return maxSum - minSum;
    }

    // Sum of maximum elements
    public long sumMax(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];

        int top = -1;

        // Previous Greater or Equal
        for (int i = 0; i < n; i++) {

            while (top >= 0 && nums[stack[top]] < nums[i]) {
                top--;
            }

            left[i] = (top == -1) ? -1 : stack[top];

            stack[++top] = i;
        }

        top = -1;

        // Next Greater
        for (int i = n - 1; i >= 0; i--) {

            while (top >= 0 && nums[stack[top]] <= nums[i]) {
                top--;
            }

            right[i] = (top == -1) ? n : stack[top];

            stack[++top] = i;
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {

            long leftCount = i - left[i];
            long rightCount = right[i] - i;

            sum += (long) nums[i] * leftCount * rightCount;
        }

        return sum;
    }

    // Sum of minimum elements
    public long sumMin(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];

        int top = -1;

        // Previous Smaller or Equal
        for (int i = 0; i < n; i++) {

            while (top >= 0 && nums[stack[top]] > nums[i]) {
                top--;
            }

            left[i] = (top == -1) ? -1 : stack[top];

            stack[++top] = i;
        }

        top = -1;

        // Next Smaller
        for (int i = n - 1; i >= 0; i--) {

            while (top >= 0 && nums[stack[top]] >= nums[i]) {
                top--;
            }

            right[i] = (top == -1) ? n : stack[top];

            stack[++top] = i;
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {

            long leftCount = i - left[i];
            long rightCount = right[i] - i;

            sum += (long) nums[i] * leftCount * rightCount;
        }

        return sum;
    }
}