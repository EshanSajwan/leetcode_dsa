class Solution {
    int count = 0;
    int m , n;
    int[][] grid;
    public int countPyramids(int[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;
        for(int i = 0 ; i < m ; i++){
            for(int j = 1 ; j < n - 1 ; j++){
                if(grid[i][j] == 1){
                    check(i - 1 , j - 1 , j + 1 , 0);
                    check(i + 1 , j - 1 , j + 1 , 1);
                }
            }
        }
        return count;
    }
    private void check(int row , int from , int to , int up){
        if(row == -1 || row == m || from == -1 || to == n) return;
        boolean flag = true;
        for(int i = from ; i <= to ; i++){
            if(grid[row][i] == 0){
                flag = false;
                break;
            }
        }

        if(flag) count++;
        else return;

        if(up == 0) check(row - 1 , from -1 , to + 1 , up);
        else check(row + 1 , from - 1 , to + 1 , up);
    }
}