class Solution {
    public int kthSmallest(int[][] matrix, int k) { 
        int[] result = Arrays.stream(matrix)
                     .flatMapToInt(Arrays::stream)
                     .sorted()
                     .toArray();
        return result[k - 1];
    }
}