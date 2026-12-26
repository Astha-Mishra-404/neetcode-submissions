
class Solution {
    public int countPalindromicSubsequence(String s) {
        int res = 0;

        // Try every character as the outer character
        for (char c = 'a'; c <= 'z'; c++) {

            int left = s.indexOf(c);
            int right = s.lastIndexOf(c);

            // Need at least one character between them
            if (left == -1 || right - left < 2) {
                continue;
            }

            // Count unique characters between first and last occurrence
            boolean[] seen = new boolean[26];

            for (int i = left + 1; i < right; i++) {
                seen[s.charAt(i) - 'a'] = true;
            }

            // Count distinct middle characters
            for (boolean b : seen) {
                if (b) {
                    res++;
                }
            }
        }

        return res;
    }
}
