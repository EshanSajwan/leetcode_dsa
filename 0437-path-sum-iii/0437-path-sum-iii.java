/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int res = 0;
    Map<Long , Integer> map ;
    public int pathSum(TreeNode root, int targetSum) {
        map = new HashMap<>();
        map.put(0L , 1);
        ps3(root , targetSum , 0);
        return res;
    }
    private void ps3(TreeNode root , int target , long sum){
        if(root == null) return;
        sum += root.val;        
        if(map.containsKey(sum - target)) res += map.get(sum - target);
        map.put(sum , map.getOrDefault(sum , 0) + 1);
        ps3(root.left , target , sum);
        ps3(root.right , target , sum);
        map.put(sum , map.get(sum) - 1);
    }
}