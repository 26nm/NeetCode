/*
* PROMPT:
* Given an array of integers nums, return the length of longest
* consecutive sequence of elements that can be formed
*
* A consecutive sequence is a sequence of elements in which each
* element is exactly 1 greater than the previous element.
*
* Elements do not have to be consecutive in original array
*
* CONSTRAINTS:
* 0 <= nums.length <= 10^5
* -10^9 <= nums[i] <= 10^9
*
* ALGORITHM:
* 1. Build a HashSet to store each element
*    -since dupes are not counted, we can use a set to drop entirely
*    -set should store integers
*
* 2. Transfer each element from input to the set
*
* 3. Look for a sequence starter within the HashSet
*    -any term without an (n-1) term makes an ideal sequence starter
*    -set sequence length to 0
*
* 4. While the set currently contains an n+1 term:
*    -increment sequence length
*    -increment current number
*
* 5. Record the longest sequence seen so far with Math.max
*
* 6. Return the final length
*/
class Solution {
    public int longestConsecutive(int[] nums) {
        // Create a HashSet to dedupe the array
        Set<Integer> terms = new HashSet<>();

        // Transfer each element from input to the set
        for(int num : nums) {
            terms.add(num);
        }

        // Track longest sequence seen so far, start at 0
        int longest = 0;

        // Look for a sequence starter within the set
        for(int term : terms) {
            // If a term does not have an n-1, 
            // set it as sequence starter
            if(!terms.contains(term - 1)) {
                int current = term;

                // Track the current length, start at 0
                int length = 1;

                // Grow the sequence while a term has
                // an (n+1) term
                while(terms.contains(current + 1)) {
                    length++;
                    current++;
                }

                // Update the longest seen so far
                longest = Math.max(longest, length);
            }
        }

        // Return the final length
        return longest;
    }
}
