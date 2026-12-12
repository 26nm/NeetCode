/*
* PROMPT:
* Given array of integers nums and integer target, return indices i and j
* such that nums[i] + nums[j] == target and i != j
*
* You may assume every input has exactly one pair of indices i and j that
* satisfy the condition
*
* CONSTRAINTS:
* 2 <= nums.length <= 1000
* -10M <= nums[i] <= 10M
* -10M <= target <= 10M
* -Only one valid answer exists
*
* ALGORITHM:
* 1. Build a HashMap:
*    -store integer pairs (value, index)
*    -transfer each value from input to map
* 
* 2. Loop through input:
*    -calculate complement as (target - number at current index)
*    -if the map already contains complement
*     -return new array containing [complement, index]
*    -otherwise add complement to map at current index
*
* 3. If not solution found, return empty array
*/
class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Create a HashMap to store "seen" complements
        Map<Integer, Integer> seen = new HashMap<>();

        // Loop through input to find complements
        for(int i = 0; i < nums.length; i++) {
            // Get complement as (target - num @ cur idx)
            int complement = target - nums[i];

            // Check if the map already contains complement
            if(seen.containsKey(complement)) {
                // If complement is found, return arr
                // {complement idx, current idx}
                return new int[]{seen.get(complement), i};
            }

            // Otherwise add complement to map
            // at {complement, current idx}
            seen.put(nums[i], i);
        }

        // Return empty array ()
        return new int[]{};
    }
}
