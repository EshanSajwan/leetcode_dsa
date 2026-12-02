class Solution {
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        int[][] arr = new int[n][2];
        for(int i = 0 ; i < n ; i++){
            arr[i] = new int[]{speed[i] , efficiency[i]};
        }
        Arrays.sort(arr , (a,b) -> Integer.compare(b[1] , a[1]));
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        long sum = 0 , maxi = 0;
        for(int[] x : arr){
            sum += x[0];
            pq.offer(x[0]);
            if(pq.size() > k) sum -= pq.poll();
            maxi = Math.max(maxi , sum * x[1]);
        }
        return (int)(maxi % 1000000007);
    }
}