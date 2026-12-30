class Solution {
    public String kthDistinct(String[] arr, int k) {
        StringBuilder sb = new StringBuilder();
        
        for (String word : arr) {
            sb.append(" ").append(word).append(" ");
        }

        for (String word : arr) {
            String token = " " + word + " ";
            if (sb.indexOf(token) == sb.lastIndexOf(token)) {
                k--;
                if (k == 0) {
                    return word;
                }
            }
        }

        return "";
    }
}
