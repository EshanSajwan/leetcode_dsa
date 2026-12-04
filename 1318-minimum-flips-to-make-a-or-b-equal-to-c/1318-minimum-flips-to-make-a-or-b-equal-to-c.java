class Solution {
    public int minFlips(int a, int b, int c) {
        int res = 0;
        while(c > 0 ){
            int aBit = a & 1 , bBit = b & 1 , cBit = c & 1;
            if(cBit == 0){
                res += aBit + bBit;
            }
            else {
                if(aBit == 0 && bBit == 0) res++;
            }
            a = a >> 1;
            b = b >> 1;
            c = c >> 1;
        }
        while(a > 0){
            res += a & 1;
            a = a >> 1;
        }
        while(b > 0){
            res += b & 1;
            b = b >> 1;
        }
        return res;
    }
}