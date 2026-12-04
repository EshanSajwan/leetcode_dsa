class Solution {
    int[][] dp;
    public int minDistance(String word1, String word2) {
        dp = new int[word1.length()][word2.length()];
        for(int i = 0 ; i < word1.length() ; i++)
        Arrays.fill(dp[i] , -1);
        return rec(0 , word1 , 0 , word2);
    }
    private int rec(int i , String s1 , int j , String s2){
        if(i == s1.length()) return s2.length() - j;
        if(j == s2.length()) return s1.length() - i;
        if(dp[i][j] != -1) return dp[i][j];
        if(s1.charAt(i) == s2.charAt(j))
        return dp[i][j] = rec(i +1 , s1 , j + 1 , s2);
        return dp[i][j] = 1 + Math.min( rec(i + 1 , s1 , j , s2) , 
                Math.min(rec(i , s1 , j + 1 , s2) ,
                 rec(i + 1 , s1 , j + 1 , s2)));
    }
}