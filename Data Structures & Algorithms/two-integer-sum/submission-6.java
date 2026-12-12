/*
* PROMPT:
* Given array of integers nums and integer target, return indices i and j
* such that nums[i] + nums[j] == target and i != j
*
* You may assume that every input has exactly one pair of indices i and j
* satisfying condition
*
* Return answer with smaller index first
*
* CONSTRAINTS:
* 2 <= nums.length <= 1000
* -10M <= nums[i] <= 10M
* -10M <= target <= 10M
* Only 1 valid answer exists
*
* Algorithm:
* 1. Create HashMap to store integer pairs:
*    -(num, idx)
*
* 2. Loop through input (start to finish):
*    -calculate comp as (target - num(idx))
*    -if comp is in HashMap: return [idx(comp), cur_idx]
*    -otherwise add [cur, idx] to map
*
* 3. Return empty array if no solution exists
*/
class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Create HashMap to store integer pairs (num, idx)
        Map<Integer, Integer> seen = new HashMap<>();

        // Loop through input
        for(int i = 0; i < nums.length; i++) {
            // Calculate comp as (target - num(idx))
            int comp = target - nums[i];

            // Check if comp already exists in map
            if(seen.containsKey(comp)) {
                // If match is found, return [idx(comp), cur_idx]
                return new int[]{seen.get(comp), i};
            }

            // Otherwise, add [cur, idx] to map
            seen.put(nums[i], i);
        }

        // Return empty array
        return new int[]{};
    }
}
