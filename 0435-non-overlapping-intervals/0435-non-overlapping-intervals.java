class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals , (a,b) -> Integer.compare(a[1] , b[1]));
        int res = 0 , x = -50001;
        for(int i = 0 ; i < intervals.length ; i++){
            int start = intervals[i][0] , end = intervals[i][1];
            if(start < x){
                res++;
            } 
            else x = end;
        }
        return res;
    }
}