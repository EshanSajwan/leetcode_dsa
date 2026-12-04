class Solution {
    int[] dp ;
    public int minCostClimbingStairs(int[] cost) {
        dp = new int[cost.length + 1];
        Arrays.fill(dp , -1);
        return rec(0 , cost);
    }        
    private int rec(int i , int[] cost){
        if(i > cost.length) return 0;
        if(dp[i] != -1) return dp[i];
        int c = i == 0 ? 0 : cost[i - 1];
        return dp[i] = c + Math.min(rec(i + 1 , cost) , rec(i + 2 ,  cost));
    }
}