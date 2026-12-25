
class Solution {
    public int maximalRectangle(char[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int[] heights = new int[cols];
        int maxArea = 0;

        for (int r = 0; r < rows; r++) {

            // Build histogram heights for current row
            for (int c = 0; c < cols; c++) {
                if (matrix[r][c] == '1') {
                    heights[c]++;
                } else {
                    heights[c] = 0;
                }
            }

            // Find largest rectangle in histogram
            maxArea = Math.max(maxArea, largestRectangle(heights));
        }

        return maxArea;
    }

    private int largestRectangle(int[] heights) {
        int n = heights.length;
        int maxArea = 0;

        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i <= n; i++) {

            int currHeight = (i == n) ? 0 : heights[i];

            while (top >= 0 && heights[stack[top]] > currHeight) {

                int height = heights[stack[top--]];

                int width = (top == -1)
                            ? i
                            : i - stack[top] - 1;

                maxArea = Math.max(maxArea, height * width);
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return maxArea;
    }
}

