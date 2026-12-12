/*
* PROMPT:
* Given two strings s and t, return true if two strings are anagrams
* of each other, otherwise return false
*
* Two strings are anagrams if they contain same characters, with
* each character appearing same number of times, regardless of order
*
* CONSTRAINTS:
* 1 <= s.length, t.length <= 5 * 10^4
* s and t consist of lowercase English letters
*
* ALGORITHM:
* 1. Check if strings have same length
*    -if lengths differ, return false
*
* 2. Make fixed-length int array of 26 to represent alphabet
*
* 3. Loop through String s, char-by-char:
*    -increment each ASCII index for every char encounter
*    -also loop through string t, char-by-char
*    -decrement each ASCII index for every char encounter
*
* 4. Check if freq values are "zeroed out"
*    -if every freq value for each char is "zeroed out", strings are anagrams
*    -otherwise, strings are different
*/
class Solution {
    public boolean isAnagram(String s, String t) {
        // Check if strings are differing length first
        // If lengths differ, immediately return false
        if(s.length() != t.length()) return false;

        // Make fixed-length array to hold letter frequencies
        int[] freqs = new int[26];

        // Loop through String s to get char frequencies
        for(char ch : s.toCharArray()) {
            freqs[ch - 'a']++;
        }

        // Loop through String t to cancel out char frequencies
        for(char ch : t.toCharArray()) {
            freqs[ch - 'a']--;
        }

        // Pass through freq array to see if freqs "zeroed out"
        for(int freq : freqs) {
            // If freq > 0, strings are different (not balanced!)
            if(freq != 0) return false;
        }

        // Strings are same
        return true;

    }
}
