
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        // Step 1: Find the maximum pile
        int max = 0;

        for (int i = 0; i < piles.length; i++) {
            max = Math.max(max, piles[i]);
        }

        // Step 2: Set Binary Search boundaries
        int left = 1;
        int right = max;

        // Step 3: Binary Search
        while (left <= right) {

            int mid = left + (right - left) / 2;

            // Step 4: Calculate total hours
            long totalHours = 0;

            for (int i = 0; i < piles.length; i++) {
                totalHours += (piles[i] + (long) mid - 1) / mid;
            }

            // Step 5: Check whether Koko can finish
            if (totalHours <= h) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        // Step 6: Return minimum possible speed
        return left;
    }
}
