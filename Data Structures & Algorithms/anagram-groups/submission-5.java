/*
 *
 */
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Create list to hold result
        Map<String, List<String>> result = new HashMap<>();

        // Iterate through input
        for(String str : strs) {
            // Create fixed-size frequency array for each string
            int[] charFreqs = new int[26];

            // Record ASCII value frequencies
            for(char ch : str.toCharArray()) {
                charFreqs[ch - 'a']++;
            }

            // Use frequency array to make unique identifier, as a String
            StringBuilder keyBuilder = new StringBuilder();

            // Append a '#' to turn freq array into a string
            for(int freq : charFreqs) {
                keyBuilder.append('#').append(freq);
            }

            // Convert StringBuilder to String
            String key = keyBuilder.toString();

            // Make a new bucket for string key if not already existing
            result.putIfAbsent(key, new ArrayList<>());

            // Put each String into its bucket by key
            result.get(key).add(str);
        }

        // Return resulting list
        return new ArrayList<>(result.values());
    }
}
