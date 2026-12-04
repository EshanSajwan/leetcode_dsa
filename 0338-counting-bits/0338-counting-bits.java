class Solution {
    public int[] countBits(int n) {
        int ans[] = new int[n + 1];
        for(int i = 0; i < n + 1 ; i++)
        ans[i] = count(i);
        return ans;
    }
    private int count(int num){
        int res = 0;
        while(num > 0){
            res += num & 1;
            num = num >> 1;
        }
        return res;
    }
}