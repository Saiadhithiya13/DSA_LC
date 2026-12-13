class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> hash = new HashSet<Integer>();
        HashSet<Integer> ans = new HashSet<Integer>();

          for (int num : nums1) {
            set.add(num);
        }

        for (int num : nums2) {
            if (set.contains(num)) {
                ans.add(num);
            }
        }

        int[] result = new int[ans.size()];
        int i = 0;
        for(int num : ans) {
            result[i++] = num;
        }
    }
}