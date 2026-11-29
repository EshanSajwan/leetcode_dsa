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
    int count_good = 0;
    public int goodNodes(TreeNode root) {
        find_good(root , root.val);
        return count_good;
    }
    private void find_good(TreeNode root , int maxi){
        if(root == null) return;
        if(root.val >= maxi) count_good++;
        find_good(root.left , Math.max(maxi , root.val));
        find_good(root.right , Math.max(maxi , root.val));
    }
}