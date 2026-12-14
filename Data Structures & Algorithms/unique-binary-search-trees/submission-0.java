
class Solution {
    public int numTrees(int n) {
        // dp[i] = number of unique BSTs with i nodes
        int[] dp = new int[n + 1];

        // Base case: Empty tree has 1 possible structure
        dp[0] = 1;

        // Calculate number of BSTs for each size
        for (int nodes = 1; nodes <= n; nodes++) {

            // Try every node as the root
            for (int root = 1; root <= nodes; root++) {

                int left = root - 1;
                int right = nodes - root;

                dp[nodes] += dp[left] * dp[right];
            }
        }

        return dp[n];
    }
}

