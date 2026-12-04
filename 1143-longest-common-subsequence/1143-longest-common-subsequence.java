class Solution {
    int[][] dp;
    public int longestCommonSubsequence(String text1, String text2) {
        dp = new int[text1.length()][text2.length()];
        for(int i = 0 ; i < text1.length() ; i++) 
        Arrays.fill(dp[i] , -1);
        return lcs(0 , text1 , 0 , text2);
    }
    private int lcs(int i , String s1 , int j , String s2){
        if(s1.length() == i || s2.length() == j) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        if(s1.charAt(i) == s2.charAt(j))
        return dp[i][j] = 1 + lcs(i + 1 , s1 , j + 1 , s2);
        return dp[i][j] = Math.max(lcs(i + 1 , s1 , j , s2) ,
                            lcs(i , s1 , j + 1 , s2));
    }
}