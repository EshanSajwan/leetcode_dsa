class Solution {
    boolean visit[];
    int[][] isConnected;
    int n;
    public int findCircleNum(int[][] isConnected) {
        this.isConnected = isConnected;
        n = isConnected.length;
        visit = new boolean[n];
        int count = 0;
        for(int i = 0 ; i < n ; i++){
            if(visit[i]) continue;
            dfs(i);
            count++;
        }
        return count;
    }
    private void dfs(int city){
        visit[city] = true;
        for(int i = 0 ; i < n ; i++){
            if(i != city && isConnected[city][i] == 1 && !visit[i]) {
                dfs(i);
            }
        }
    }
}