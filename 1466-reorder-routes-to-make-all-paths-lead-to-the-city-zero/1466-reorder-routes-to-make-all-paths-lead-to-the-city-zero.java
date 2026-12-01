class Solution {
    int[] visit;
    List<Integer>[] adj ;
    public int minReorder(int n, int[][] connections) {
        visit = new int[n];
        adj = new ArrayList[n];
        for(int i = 0 ; i < n ; i++) {
            adj[i] = new ArrayList<>();
        }
        for(int c[] : connections){
            adj[c[0]].add(c[1]);
            adj[c[1]].add(-c[0]);
        }
        return dfs(0);
    }
    private int dfs(int node ){
        visit[node] = 1;
        int res = 0;
        for(int vx : adj[node]){
            if(visit[Math.abs(vx)] == 0){
                res += dfs(Math.abs(vx)) + (vx > 0 ? 1 : 0);
            }
        }
        return res;
    }
}