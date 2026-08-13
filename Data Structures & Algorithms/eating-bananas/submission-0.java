class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1, right = 1;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }
        while(left<right){
            int mid=left+(right-left)/2;
            int hourSpent = 0;
            // Iterate over the piles and calculate hourSpent.
            // We increase the hourSpent by ceil(pile / mid)
            for (int pile : piles) {
                hourSpent += Math.ceil((double) pile / mid);
            }
            // Check if mid is a workable speed, and cut the search space by half.
            if (hourSpent <= h) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        // Once the left and right boundaries coincide, we find the target value,
        // that is, the minimum workable eating speed.
        return right;
    }
}
