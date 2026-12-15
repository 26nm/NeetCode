/*
* PROMPT:
* Given an integer array nums, return an array output where output[i]
* is product of all elements of nums except nums[i]
*
* Each product is guaranteed to fit in 32-bit integer
*
* CONSTRAINTS:
* 2 <= nums.length <= 10^5
* -30 <= nums[i] <= 30
* The product of any prefix or suffix of nums is guaranteed to fit in 32-bit int
*
* ALGORITHM:
* 1. Create new int array to hold products
*    -size should be same as input
*    -initialize value at index 0 to 1
*
* 2. Pass through the input array once
*    -start at index 1
*    -work from left to right
*    -set current index in result to 
      (prev index in result) x (prev index in input)
*
* 3. Declare a suffix to preserve derived products from step 1
*    -initialize to 1
*
* 4. Pass through the resulting array, from right to left
*    -set the value at current index to (itself x suffix)
*    -update the suffix to corresponding value at same index in input
*
* 5. Return resulting array
*/
class Solution {
    public int[] productExceptSelf(int[] nums) {
        // Create new int array to hold products
        int[] result = new int[nums.length];

        // Initialize value at first index to 1
        result[0] = 1;

        // Pass through the input array, start at index 1
        for(int i = 1; i < nums.length; i++) {
            // Derive values at current index by multiplying values
            // to the left of current index
            result[i] = nums[i - 1] * result[i - 1];
        }

        // Declare a suffix to preserve derived products from step 1
        int suffix = 1;

        // Pass through resulting array from right to left
        for(int i = result.length - 1; i >= 0; i--) {
            // Derive values at current index by multiplying itself
            // by suffix
            result[i] *= suffix;

            // Update suffix to itself times corresponding index value 
            // from input
            suffix *= nums[i];
        }

        // Return resulting array
        return result;
    }
}  
