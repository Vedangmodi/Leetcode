
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];

        // Longest arithmetic subarray ending at index i
        left[0] = 1;
        left[1] = 2;

        for (int i = 2; i < n; i++) {
            int d1 = nums[i] - nums[i - 1];
            int d2 = nums[i - 1] - nums[i - 2];

            if (d1 == d2) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // Longest arithmetic subarray starting at index i
        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            int d1 = nums[i + 1] - nums[i];
            int d2 = nums[i + 2] - nums[i + 1];

            if (d1 == d2) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        // Answer without modification
        int ans = 2;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);
        }

        // Try modifying each index
        for (int i = 0; i < n; i++) {

            // Extend from left
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Extend from right
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Connect both sides through modified element
            if (i > 0 && i < n - 1) {

                int sum = nums[i - 1] + nums[i + 1];

                if (sum % 2 == 0) {

                    int d = (nums[i + 1] - nums[i - 1]) / 2;

                    int l = 1;
                    int r = 1;

                    if (i >= 2 &&
                        nums[i - 1] - nums[i - 2] == d) {
                        l = left[i - 1];
                    }

                    if (i + 2 < n &&
                        nums[i + 2] - nums[i + 1] == d) {
                        r = right[i + 1];
                    }

                    ans = Math.max(ans, l + 1 + r);
                }
            }
        }

        return ans;
    }
}
