class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long low = 1, high = (long) Arrays.stream(time).min().getAsInt() * totalTrips;

        while(low < high) {
            long mid = low + (high - low) / 2;
            long trips = 0;

            for(int t : time) {
                trips += mid / t;
            }

            if(trips >= totalTrips)
                high = mid;
            else
                low = mid + 1;
        }

        return low;
    }
}