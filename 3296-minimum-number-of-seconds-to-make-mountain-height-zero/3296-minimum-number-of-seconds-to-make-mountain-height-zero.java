class Solution {
    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        long lo = 1, hi = 1_000_000_000_000_000_0L; 

        while (lo < hi) {
            long mid = (lo + hi) / 2;
            long cleared = 0;

            for (int w : workerTimes) {
                cleared += (long) ((-1 + Math.sqrt(1 + 8.0 * mid / w)) / 2);
                if (cleared >= mountainHeight) break;
            }

            if (cleared >= mountainHeight) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }
}