
class Solution {
    public List<String> mostVisitedPattern(String[] username, int[] timestamp, String[] website) {

        int n = username.length;

        // Step 1: Sort visits by timestamp
        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, (a, b) -> timestamp[a] - timestamp[b]);

        // Step 2: Group websites by username
        Map<String, List<String>> userSites = new HashMap<>();

        for (int i : indices) {
            userSites.putIfAbsent(username[i], new ArrayList<>());
            userSites.get(username[i]).add(website[i]);
        }

        // Step 3: Count unique 3-website patterns
        Map<List<String>, Integer> count = new HashMap<>();

        for (List<String> sites : userSites.values()) {

            Set<List<String>> seen = new HashSet<>();

            int size = sites.size();

            for (int i = 0; i < size; i++) {
                for (int j = i + 1; j < size; j++) {
                    for (int k = j + 1; k < size; k++) {

                        List<String> pattern = Arrays.asList(
                            sites.get(i),
                            sites.get(j),
                            sites.get(k)
                        );

                        // Count each pattern only once per user
                        seen.add(pattern);
                    }
                }
            }

            // Update global frequency
            for (List<String> pattern : seen) {
                count.put(pattern, count.getOrDefault(pattern, 0) + 1);
            }
        }

        // Step 4: Find maximum frequency
        // Break ties lexicographically
        List<String> result = new ArrayList<>();
        int maxCount = 0;

        for (List<String> pattern : count.keySet()) {

            int freq = count.get(pattern);

            if (freq > maxCount ||
                (freq == maxCount && compare(pattern, result) < 0)) {

                maxCount = freq;
                result = pattern;
            }
        }

        return result;
    }

    // Lexicographical comparison
    private int compare(List<String> a, List<String> b) {

        for (int i = 0; i < 3; i++) {
            int cmp = a.get(i).compareTo(b.get(i));

            if (cmp != 0) {
                return cmp;
            }
        }

        return 0;
    }
}
