class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        // L[i]: longest arithmetic subarray ending at i
        int[] L = new int[n];
        L[0] = 1;
        for (int i = 1; i < n; i++) {
            L[i] = 2;
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            }
        }

        // R[i]: longest arithmetic subarray starting at i
        int[] R = new int[n];
        R[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            R[i] = 2;
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            }
        }

        int ans = 0;
        for (int i = 0; i < n; i++) ans = Math.max(ans, L[i]); // no change needed

        // replaced element is an endpoint
        for (int i = 1; i < n; i++) ans = Math.max(ans, L[i - 1] + 1);
        for (int i = 0; i < n - 1; i++) ans = Math.max(ans, R[i + 1] + 1);

        // replaced element is interior
        for (int i = 1; i < n - 1; i++) {
            int diff = nums[i + 1] - nums[i - 1];
            if (diff % 2 != 0) continue;
            int d = diff / 2;
            int left = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? L[i - 1] : 1;
            int right = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? R[i + 1] : 1;
            ans = Math.max(ans, left + 1 + right);
        }

        return ans;
    }
}