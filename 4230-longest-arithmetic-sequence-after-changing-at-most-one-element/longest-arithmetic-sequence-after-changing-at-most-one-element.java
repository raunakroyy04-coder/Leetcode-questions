class Solution {
    public int longestArithmetic(int[] nums) {
         int n = nums.length;
         int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Initialize
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            left[i] = 2;
        }

        right[n - 1] = 1;

        for (int i = 0; i < n - 1; i++) {
            right[i] = 2;
        }

        // Step 2: Calculate left DP
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;
            }
        }
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            }
        }

        // Step 4: Initial answer
        int ans = Math.max(left[n - 2], right[1]) + 1;

        // Step 5: Try replacing every middle element
        for (int i = 1; i < n - 1; i++) {

            // Extend from left or right
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            // Try joining left and right
            int diff = nums[i + 1] - nums[i - 1];

            if (diff % 2 == 0) {
                int d = diff / 2;

                int a = 1;
                int b = 1;

                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == d) {
                    a = left[i - 1];
                }

                if (i < n - 2 &&
                    nums[i + 2] - nums[i + 1] == d) {
                    b = right[i + 1];
                }

                ans = Math.max(ans, a + b + 1);
            }
        }

        return ans;
    }
}