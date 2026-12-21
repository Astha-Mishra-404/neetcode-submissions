class Solution {
    public int minAbsDifference(int[] nums, int goal) {
        int n = nums.length;

        // Split array into two halves
        List<Long> left = new ArrayList<>();
        List<Long> right = new ArrayList<>();

        generateSums(nums, 0, n / 2, 0, left);
        generateSums(nums, n / 2, n, 0, right);

        // Sort second half for binary search
        Collections.sort(right);

        long ans = Long.MAX_VALUE;

        // Check every subset sum from left half
        for (long sum : left) {
            long target = goal - sum;

            // Find closest sum in right half
            int idx = lowerBound(right, target);

            // Check current element
            if (idx < right.size()) {
                ans = Math.min(ans,
                    Math.abs(sum + right.get(idx) - goal));
            }

            // Check previous element
            if (idx > 0) {
                ans = Math.min(ans,
                    Math.abs(sum + right.get(idx - 1) - goal));
            }

            // Exact answer found
            if (ans == 0) {
                return 0;
            }
        }

        return (int) ans;
    }

    // Generate all possible subset sums
    private void generateSums(
        int[] nums, int start, int end,
        long sum, List<Long> result
    ) {
        if (start == end) {
            result.add(sum);
            return;
        }

        // Exclude current element
        generateSums(nums, start + 1, end, sum, result);

        // Include current element
        generateSums(nums, start + 1, end,
                     sum + nums[start], result);
    }

    // Find first index where value >= target
    private int lowerBound(List<Long> arr, long target) {
        int left = 0;
        int right = arr.size();

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}

