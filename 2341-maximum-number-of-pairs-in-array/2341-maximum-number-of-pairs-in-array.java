class Solution {
    public int[] numberOfPairs(int[] nums) {
        int[] f = new int[101];
        for(int i : nums) f[i]++;
        int a1 = 0 , a2 = 0;
        for(int i : f){
            if(i > 0){
                a1 += i / 2;
                a2 += i % 2;
            }
        }
        return new int[]{a1 , a2};
    }
}