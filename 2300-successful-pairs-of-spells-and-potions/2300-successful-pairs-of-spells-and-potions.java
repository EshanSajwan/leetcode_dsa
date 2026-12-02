class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int n = spells.length ,m = potions.length;
        Arrays.sort(potions);
        int[] pairs = new int[n];
        for(int i = 0 ; i < n ; i++){
            int l = 0 , r = m - 1;
            while(l < r){
                int mid = l + (r - l) / 2;
                if((long)spells[i] * potions[mid] >= success) r = mid;
                else l = mid + 1;
            }
            if((long)spells[i] * potions[l] < success ) pairs[i] = 0;
            else pairs[i] = m - l;
        }
        return pairs;
    }
}