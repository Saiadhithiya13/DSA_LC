class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        int sol = 0;
        for(int i = 1; i < n - 1; i++) {
            if(nums[i - 1] < nums[i] && nums[i + 1] < nums[i])
                sol = i;
        }
        return sol;
    }
}