class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Empty prefix sum has remainder 0
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {
            prefixSum += num;

            // Handle negative numbers
            int remainder = ((prefixSum % k) + k) % k;

            // Count previous prefix sums with same remainder
            count += map.getOrDefault(remainder, 0);

            // Store current remainder
            map.put(remainder,
                    map.getOrDefault(remainder, 0) + 1);
        }

        return count;
    }
}
