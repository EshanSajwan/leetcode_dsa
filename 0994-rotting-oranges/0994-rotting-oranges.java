class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length , n = grid[0].length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[2] , b[2]));
        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n ; j++){
                if(grid[i][j] == 2) pq.offer(new int[]{i , j , 0});
            }
        }
        int time = 0;
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int i = curr[0] , j = curr[1] , currTime = curr[2];
            time = Math.max(time , currTime);
            int[][] Dir = {{-1 , 0} , {1 , 0} , {0 , 1} , {0 , -1}};
            for(int[] dir : Dir){
                int r = i + dir[0] , c = j + dir[1];
                if(r > -1 && c > -1 && r < m && c < n && grid[r][c] == 1){
                    grid[r][c] = 2;
                    pq.offer(new int[]{r , c , currTime + 1});
                }
            }
        }
        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n ; j++){
                if(grid[i][j] == 1) return -1;
            }
        }
        return time;
    }
}