
class Solution {
    public int minSubarray(int[] nums, int p) {

        long total = 0;

        for (int num : nums) {
            total += num;
        }

        int rem = (int)(total % p);

        // Already divisible
        if (rem == 0) {
            return 0;
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        // Prefix remainder 0 exists before index 0
        map.put(0, -1);

        int prefix = 0;
        int res = nums.length;

        for (int i = 0; i < nums.length; i++) {

            prefix = (prefix + nums[i]) % p;

            // Required previous prefix remainder
            int target = (prefix - rem + p) % p;

            // Check if required remainder exists
            if (map.containsKey(target)) {
                res = Math.min(res, i - map.get(target));
            }

            // Store the latest index
            map.put(prefix, i);
        }

        // Cannot remove the entire array
        return res == nums.length ? -1 : res;
    }
}
