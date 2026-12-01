class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int m = maze.length , n = maze[0].length;
        PriorityQueue<int[]> q = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[2] , b[2])
        );
        q.offer(new int[]{entrance[0] , entrance[1] , 0});
        maze[entrance[0]][entrance[1]] = '+';
        while(!q.isEmpty()){
            // int size = q.size();
            // while(size-- > 0){
                int[] curr = q.poll();
                int i = curr[0] , j = curr[1] , steps = curr[2];
                
                if((i == 0 || i == m - 1 || 
                    j == 0 || j == n - 1) && steps > 0)
                    return steps;

                int[][] Dir = {{-1 , 0} ,{0 , 1} ,{1 , 0} , {0 , -1}};
                
                for(int[] dir : Dir){
                    int r = i + dir[0] , c = j + dir[1];
                    if(r > -1 && r < m && c > -1 && c < n && 
                        maze[r][c] == '.'){
                        
                        maze[r][c] = '+';
                        
                        q.offer(new int[]{r , c , steps + 1});
                    }
                }
            // }
        }
        return -1;
    }
}