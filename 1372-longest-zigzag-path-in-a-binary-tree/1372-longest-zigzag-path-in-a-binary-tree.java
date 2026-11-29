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
    int zz = 0;
    public int longestZigZag(TreeNode root) {
        // 0 -> left se aya
        // 1 -> right se aya
        if(root.right != null) goDeep(root.right , 0 , 1);
        if(root.left != null) goDeep(root.left , 1 , 1);
        return zz;
    }
    private void goDeep(TreeNode root , int from , int count){
        zz = Math.max(zz , count);
        if(root.right != null){
            if(from == 0) goDeep(root.right , 0 , 1);
            else goDeep(root.right , 0 , count + 1);
        }
        if(root.left != null){
            if(from == 0) goDeep(root.left , 1 , count + 1);
            else goDeep(root.left , 1 , 1);
        }
    }
}