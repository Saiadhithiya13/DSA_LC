class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        int prefixSum[] = new int[n + 1];
        prefixSum[0] = 0;

        for(int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }

        for(int start = 0; start < n; start++) {
            for(int end = start + 1; end <= n; end++) {
                if(prefixSum[end] - prefixSum[start] == k) {
                    count++;
                }
            }
            
        }
        return count;
    }
}