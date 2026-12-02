class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int i = 1 , j = 0;
        for(int p : piles) if(j < p) j = p;
        while(i < j){
            int mid = i + (j - i) / 2;
            int hours = 0;
            for(int k = 0 ; k < piles.length && hours <= h ; k++){
                hours += (piles[k] / mid) + (piles[k] % mid == 0 ? 0 : 1);
            }
            if(hours <= h) j = mid ;
            else i = mid + 1;
        }
        return i;
    }
}