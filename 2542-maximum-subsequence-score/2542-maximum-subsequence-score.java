class Solution {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        int[][] arr = new int[nums1.length][2];
        for(int i = 0 ; i < nums1.length ; i++){
            arr[i][0] = nums1[i];
            arr[i][1] = nums2[i];
        }
        Arrays.sort(arr , (a,b) -> Integer.compare(b[1] , a[1]));
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        long maxi = 0 , sum = 0;
        for(int i = 0 ; i < arr.length ; i++){
            sum += arr[i][0];
            pq.offer(arr[i][0]);
            if(pq.size() > k) sum -= pq.poll();
            if(pq.size() == k) maxi = Math.max(maxi , sum * arr[i][1]);
        }
        return maxi;
    }
}