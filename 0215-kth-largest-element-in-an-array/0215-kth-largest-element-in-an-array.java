class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minH = new PriorityQueue<>();
        for(int i : nums){
            if(minH.size() < k) minH.offer(i);
            else if(minH.size() == k && minH.peek() < i) {
                minH.poll();
                minH.offer(i);
            }
        }
        return minH.peek();
    }
}