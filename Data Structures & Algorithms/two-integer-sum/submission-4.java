/**
* PROMPT:
* Given array of integers num and integer target, return
* indices i and j such that nums[i] + nums[j] == target
* and i != j
*
* CONSTRAINTS:
* 2 <= num.length <= 1000
* -10m <= nums[i] <= 10m
* -10m <= target <= 10m
* only 1 valid solution per test case
*
* ALGORITHM:
* -We can use HashMap for O(1) lookups for an existing
*  complement sum
* -We start by iterating through input array
* -We look up whether (target - current element) exists
*  -if so, we return current index and index of said element
* -If no solution exists, we return {}
*/
class Solution {
    public int[] twoSum(int[] nums, int target) {
        // HashMap for fast lookup
        Map<Integer, Integer> seen = new HashMap<>();

        // iterate through input
        for(int i = 0; i < nums.length; i++) {
            // calc complement
            int complement = target - nums[i];

            // check if complement exists
            if(seen.containsKey(complement)) {
                // if exists, return current index and
                    // index of complement
                return new int[]{seen.get(complement), i};
            }

            // otherwise, add complement to the map
            seen.put(nums[i], i);
        }

        // return empty if no solution exists
        return new int[]{};
    }
}
