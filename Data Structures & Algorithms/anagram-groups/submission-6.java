/*
* PROMPT:
* Given array of strings strs, group all anagrams together into sublists
* You may return output in any order
*
* An anagram is a string that contains the exact same characters as
* another string, but order of characters can be different
*
* CONSTRAINTS:
* 1 <= strs.length <= 10^4
* 0 <= strs[i].length <= 100
* strs[i] made up of lowercase English letters
*
* ALGORITHM:
* 1. Create a HashMap to key each anagram by common "key string"
*    -[key_string, list]
*
* 2. For each string in input:
*    -create fixed-size int array to store ASCII value frequencies
*    -turn this into a string (put "#" between each frequency)
*    -create a new bucket for this string key
*    -insert strings into respective buckets by their freq array
*
* 3. Return resulting list
*/
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Create HashMap to key each anagram by "common key string"
        Map<String, List<String>> anagrams = new HashMap<>();

        // Process each String in input
        for(String str : strs) {
            // For each string, build fixed-size freq array
            int[] charFreqs = new int[26];

            // Populate freq array with ASCII freqs
            for(char ch : str.toCharArray()) {
                charFreqs[ch - 'a']++;
            }

            // Convert each freq array into String using StringBuilder
            StringBuilder keyBuilder = new StringBuilder();

            for(int freq : charFreqs) {
                keyBuilder.append('#').append(freq);
            }

            // Convert newly created freq array key to String
            String key = keyBuilder.toString();

            // Create new bucket for String key
            anagrams.putIfAbsent(key, new ArrayList<>());

            // Put each string into their respective buckets
            anagrams.get(key).add(str);
        }

        // Return resulting list
        return new ArrayList<>(anagrams.values());
    }
}
