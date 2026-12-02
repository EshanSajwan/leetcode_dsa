class Solution {
    public long totalCost(int[] costs, int k, int candidates) {
        long res = 0;
        int i = 0 , j = costs.length -1;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> {
            if(a[0] == b[0]) return Integer.compare(a[1] , b[1]);
            return Integer.compare(a[0] , b[0]);
        });
        int x = 2 * candidates;
        while(x > 0 && i <= j){
            pq.offer(new int[]{costs[i] , i});
            x--;
            if(i != j) {
                pq.offer(new int[]{costs[j] , j});
                x--;
            }
            i++;
            j--;
        }
        while(k-- > 0){
            int[] curr = pq.poll();
            if(i <= j){
                if(curr[1] <= i) pq.offer(new int[]{costs[i] , i++});
                else pq.offer(new int[]{costs[j] , j--});
            }
            res += curr[0];
        }
        return res;
    }
}