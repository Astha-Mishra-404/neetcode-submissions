
class Solution {
    public int sumSubarrayMins(int[] arr) {
        int MOD = 1_000_000_007;
        int n = arr.length;

        Stack<Integer> stack = new Stack<>();
        long result = 0;

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || arr[stack.peek()] > arr[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty()
                        ? mid + 1
                        : mid - stack.peek();

                int right = i - mid;

                long contribution = (long) arr[mid] * left * right;

                result = (result + contribution) % MOD;
            }

            stack.push(i);
        }

        return (int) result;
    }
}
