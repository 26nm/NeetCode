/*
* PROMPT:
* Given an integer array nums and an integer k, return the k most frequent
* elements within the array
*
* The test cases are generated such that the answer is always unique
*
* You may return output in any order
*
* CONSTRAINTS:
* 1 <= nums.length <= 10^4
* -10^3 <= nums[i] <= 10^3
* 1 <= k <= number of distinct elements in nums
*
* ALGORITHM:
* 1. Build a HashMap to store numbers and their frequencies
*    -store as <number, frequency>
*
* 2. Count frequency of each number and store in the map
*    -map.put(num, map.getOrDefault(num, 0) + 1)
*
* 3. Create an array of integer lists to store buckets for frequencies
*    -size should be (input length + 1)
*    -each index represents how many times a number appeared
*    -each list in index represents which numbers appeared i times
*    -if we don't have a bucket for a frequency, make a new one and
*     add the number to it
*
* 4. Create an integer array to hold the result
*    -size should be k elements
*
* 5. Iterate through each non-null bucket, starting from the most frequent
*    -add each number to the resulting array, shifting the index
*    -if the index equals k, stop
*
* 6. Return resulting array
*/
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Create a HashMap to store integer frequencies
        Map<Integer, Integer> numFreqs = new HashMap<>();

        // Get frequency of each number and store in map
        for(int num : nums) {
            numFreqs.put(num, numFreqs.getOrDefault(num, 0) + 1);
        }

        // Create a list of frequency buckets
        List<Integer>[] buckets = new ArrayList[nums.length + 1];

        // Create buckets for each frequency
        for(int num : numFreqs.keySet()) {
            int freq = numFreqs.get(num);

            // If we don't have a bucket for current frequency,
            // make new one
            if(buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }

            // Add the number to its respective frequency bucket
            buckets[freq].add(num);
        }

        // Create an integer array to hold the result
        int[] result = new int[k];

        // Define an index to put numbers into the result, start at 0
        int idx = 0;

        // Iterate through each bucket, start from most frequent numbers
        for(int i = buckets.length - 1; i >= 0 && idx < k; i--) {
            // Iterate through a bucket only if not null
            if(buckets[i] != null) {
                // Extract each number from the bucket into the result
                for(int num : buckets[i]) {
                    result[idx++] = num;
                    // If we have exactly k elements, stop!
                    if(idx == k) break;
                }
            }
        }

        // Return resulting array
        return result;
    }
}
