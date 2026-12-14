/*
* PROMPT:
* Design an algorithm to encode a list of strings to a string.
* The encoded string is then sent over the network and is
* decoded back to the original list of strings
*
* CONSTRAINTS
* 0 <= strs.length < 100
* 0 < strs[i].length < 200
* strs[i] contains any possible characters out of 256 valid ASCII chars
*
* ALGORITHM:
* Encoding:
* 1. Use a StringBuilder for the encoded string
*
* 2. Iterate through the list of strings
*    -For each string, append length, a delimiting character, then itself
*
* 3. Convert newly constructed encoding to a String
*
* 4. Return the result
*
* Decoding:
* 1. Create a List of Strings to hold result
*
* 2. Define a left pointer l
*    -initialize to 0
*
* 3. Iterate while l < input.length():
*    -define a right pointer r (set it to l)
*    -move r to the delimiter, parse the length
*    -move r past delimiter again
*    -take the word to the result
*    -adjust l to the next integer
*    -repeat until we have reached the end
*
* 4. Return resulting list
*/
class Solution {

    public String encode(List<String> strs) {
        // Use StringBuilder to encode String
        StringBuilder encodeSB = new StringBuilder();

        // Iterate through list of strings
        for(String str : strs) {
            // Append string length, delimiter, and string to encoding
            encodeSB.append(str.length()).append('#').append(str);
        }

        // Convert encoding to a String
        String encoding = encodeSB.toString();

        // Return resulting encoding
        return encoding;
    }

    public List<String> decode(String str) {
        // Create list of String to hold result
        List<String> decoding = new ArrayList<>();

        // Define a left pointer l
        int l = 0;

        // Iterate until we reach end of string
        while(l < str.length()) {
            // Define a right pointer r, start it with l
            int r = l;

            // Move r to the delimiter
            while(str.charAt(r) != '#') r++;

            // Parse string length and move r past delimiter
            int strLen = Integer.parseInt(str.substring(l, r));
            r++;

            // Parse current word into resulting decoding
            String word = str.substring(r, r + strLen);
            decoding.add(word);

            // Adjust left bound to the next integer
            l = r + strLen;
        }

        // Return resulting decoding
        return decoding;
    }
}
