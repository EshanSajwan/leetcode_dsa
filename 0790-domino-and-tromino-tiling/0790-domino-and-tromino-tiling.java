class Solution {
    public int numTilings(int n) {
        int a = 5 , b = 2 , c = 1;
        if(n == 1) return c;
        if(n == 2) return b;
        if(n == 3) return a;
        for(int i = 3 ; i < n ; i++){
            long x = 2L * a + c;
            x %= 1000000007;
            c = b;
            b = a;
            a = (int)x;
        }
        return a;
    }
}