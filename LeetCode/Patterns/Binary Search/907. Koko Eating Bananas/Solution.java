class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        // int ans = ;
        int maxpiles = piles[0];
        for (int i = 1; i < piles.length; i++) {
            maxpiles = Math.max(maxpiles, piles[i]);
        }
        int high = maxpiles; 
        int ans =high ;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canEat(piles, h, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    static boolean canEat(int[] piles, int hours, int speed) {
        int currentBananas = 0;
        long hrs = 0;
        for (int bananas : piles) {
            hrs += (bananas-1)/speed+1;
        }
        if(hrs>hours)
        {
            return false;
        }
        return (hrs <= hours);
    }
}