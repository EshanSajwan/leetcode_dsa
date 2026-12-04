class Solution {
    int[] dp ;
    public int rob(int[] nums) {
        dp = new int[nums.length];
        Arrays.fill(dp , -1);
        return rec(0 , nums);
    }
    private int rec(int i , int[] nums){
        if(i >= nums.length) return 0;
        if(dp[i] != -1) return dp[i];
        int rob = nums[i] + rec(i + 2 , nums);
        int not = rec(i + 1 , nums);
        return dp[i] = Math.max(rob , not);
    }
}