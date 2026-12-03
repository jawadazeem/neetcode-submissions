class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int l = weights[0];
        int h = 0;
        for (int i=0; i<weights.length; i++) {
            l = Math.max(l, weights[i]);
            h += weights[i];
        }

        int lpta = 0;

        while (l <= h) {
            int mid = l + (h-l)/2; // curr max load
            int res = sim(weights, mid);

            if (days >= res) {
                lpta = mid;
                h = mid-1;
            } else if (days < res) {
                l = mid+1;
            }
        }

        return lpta;
    }

    // returns days
    public static int sim(int[] weights, int currentMaxLoad) {
        int currSum = 0;
        int days = 1;

        for (int i=0; i<weights.length; i++) {
            if (weights[i] + currSum <= currentMaxLoad) {
                currSum += weights[i];
            } else {
                currSum = weights[i];
                days++;
            }
        }

        return days;
    }
}