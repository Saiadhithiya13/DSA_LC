class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        int freq[] = new int[n+1];

        for(int i : nums) {
            if(i > 0 && i <= nums.length) {
                freq[i] = 1;
            } 
        }
        for(int i = 1; i <= n; i++) {
            if(freq[i] == 0) {
                return i;
            }
        }
        return nums.length + 1;
    }
}