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
    public TreeNode deleteNode(TreeNode root, int key) {
        return del(root , key);
    }
    private TreeNode del(TreeNode root , int key){
        if(root == null) return null;
        if(root.val < key) {
            root.right = del(root.right , key);
            return root;
        }
        else if(root.val > key) {
            root.left = del(root.left , key);
            return root;
        }
        return delete(root);
    }
    private TreeNode delete(TreeNode root){
        TreeNode left = root.left , right = root.right;
        if(left == null && right == null) return null;
        if(left == null) return right;
        if(right == null) return left;
        fit(left , right);
        return left;
    }
    private void fit(TreeNode left , TreeNode right){
        if(left.right == null) left.right = right;
        else fit(left.right , right);
    }
}