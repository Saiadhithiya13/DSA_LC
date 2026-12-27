class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int answer[] = new int[n];

        for(int i = 0; i < n; i++) {
            answer[i] = 0; 
            for(int j = i + 1; j < n; j++) {
                if(temperatures[i] < temperatures[j]){
                    answer[i] = j - i;
                    break;
                }
            }
        }
            return answer;
    }
}