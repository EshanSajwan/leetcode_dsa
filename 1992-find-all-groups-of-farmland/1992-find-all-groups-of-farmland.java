class Solution {
    boolean visit[][];
    int[][] land;
    int m , n , a , b , c , d; 
    int[][] Dir = {{-1 , 0} , {1 , 0} , {0 , 1} , {0 , -1}};
    public int[][] findFarmland(int[][] land) {
        this.land = land;
        m = land.length;
        n = land[0].length;
        visit = new boolean[m][n];
        List<int[]> al = new ArrayList<>();
        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n ; j++){
                if(land[i][j] == 1 && !visit[i][j]){
                    a = i ; b = j ; c = i ; d = j ;
                    spread(i , j);
                    al.add(new int[]{a, b, c, d});
                }
            }
        }
        int[][] ans = new int[al.size()][4];
        for(int i = 0 ; i < al.size() ; i++){
            ans[i] = al.get(i);
        }
        return ans;
    }
    private void spread(int i , int j){
        visit[i][j] = true;
        c = Math.max(c , i);
        d = Math.max(d , j);
        for(int[] dir : Dir){
            int newR = i + dir[0] , newC = j + dir[1];
            if(newR > -1 && newC > -1 && newR < m && newC < n && land[newR][newC] == 1 && !visit[newR][newC])
            spread(newR , newC);
        }
    }
}