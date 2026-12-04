class Solution {
    int[][] dp;
    public int maxProfit(int[] prices, int fee) {
        dp = new int[prices.length][2];
        for(int i = 0 ; i < prices.length ; i++) 
        Arrays.fill(dp[i] , -1);
        return stocks(0 , 0 , prices , fee);
    }
    private int stocks(int i , int buy , int[] prices , int fee){
        if(i == prices.length) return 0;
        if(dp[i][buy]  != -1) return dp[i][buy];
        int yes = 0 , no = 0;
        if(buy == 0){
            yes = stocks(i + 1 , 1 , prices , fee) - prices[i];
            no = stocks(i + 1 , 0 , prices , fee);
        } else {
            yes = stocks(i + 1 , 0 , prices , fee) + prices[i] - fee;
            no = stocks(i + 1 , 1 , prices , fee);
        }
        return dp[i][buy] = Math.max(yes , no);
    }
}