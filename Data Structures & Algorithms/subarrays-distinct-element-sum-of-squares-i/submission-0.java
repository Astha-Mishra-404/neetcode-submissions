
class Solution {
    public int sumCounts(List<Integer> nums) {
        int n = nums.size();
        int res = 0;

        // Generate all subarrays
        for (int i = 0; i < n; i++) {
            Set<Integer> set = new HashSet<>();

            for (int j = i; j < n; j++) {
                // Add current element
                set.add(nums.get(j));

                // Count distinct elements
                int count = set.size();

                // Add square of distinct count
                res += count * count;
            }
        }

        return res;
    }
}

