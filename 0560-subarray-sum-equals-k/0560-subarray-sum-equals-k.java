class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> mpp = new HashMap<>();
        int prefixSum = 0, cnt = 0;
 
        // Setting 0 in the map.
        mpp.put(0, 1);
        for (int i = 0; i < n; i++) {
            // Add current element to the prefix sum:
            prefixSum += nums[i];
 
            /* Calculate the value to remove
            (currentPrefixSum - k)*/
            int remove = prefixSum - k;
 
            /* Add the number of subarrays 
            with the sum to be removed*/
            cnt += mpp.getOrDefault(remove, 0);
 
            /*Update the count of current
            prefix sum in the map*/
            mpp.put(prefixSum, mpp.getOrDefault(prefixSum, 0) + 1);
        }
        return cnt;
    }
}