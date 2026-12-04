class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points , (a,b) -> Integer.compare(a[0] , b[0]));
        int a = points[0][0] , b = points[0][1] , burst = 1;
        for(int i = 1 ; i < points.length ; i++){
            int x = points[i][0] , y = points[i][1];
            if(x >= a && x <= b) b = Math.min(y , b);
            else{
                burst++;
                a = x ; b = y;
            }
        }
        return burst;
    }
}