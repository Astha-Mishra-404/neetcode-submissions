
class Solution {
    public int minimumIndex(List<Integer> nums) {
        int n = nums.size();

        // Step 1: Find the dominant element
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }

            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // Step 2: Count total occurrences of candidate
        int totalCount = 0;

        for (int num : nums) {
            if (num == candidate) {
                totalCount++;
            }
        }

        // Step 3: Find the minimum valid split
        int leftCount = 0;

        for (int i = 0; i < n - 1; i++) {
            if (nums.get(i) == candidate) {
                leftCount++;
            }

            int leftLength = i + 1;
            int rightLength = n - leftLength;
            int rightCount = totalCount - leftCount;

            // Check if candidate is dominant in both parts
            if (leftCount * 2 > leftLength &&
                rightCount * 2 > rightLength) {
                return i;
            }
        }

        return -1;
    }
}
