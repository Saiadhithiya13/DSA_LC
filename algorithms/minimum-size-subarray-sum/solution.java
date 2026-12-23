class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int right;
        int n = nums.length;
        int windowSum = 0;
        int res = Integer.MAX_VALUE;

        for(right = 0; right < n; right++) {
            windowSum += nums[right];

            while(windowSum >= target) {
                res = Math.min(res, right - left + 1);
                windowSum -= nums[left];
                left++;
            }
        }
        return res == Integer.MAX_VALUE ? 0 : res;
    }
}