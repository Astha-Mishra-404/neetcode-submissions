
class Solution {
    public int[] arrayRankTransform(int[] arr) {

        // Step 1: Create a sorted copy of the array
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        // Step 2: Store each unique value with its rank
        HashMap<Integer, Integer> map = new HashMap<>();

        int rank = 1;

        for (int num : sorted) {
            if (!map.containsKey(num)) {
                map.put(num, rank);
                rank++;
            }
        }

        // Step 3: Replace original values with their ranks
        for (int i = 0; i < arr.length; i++) {
            arr[i] = map.get(arr[i]);
        }

        return arr;
    }
}
