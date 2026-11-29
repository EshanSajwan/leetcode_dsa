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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        Queue<Integer> q = new LinkedList<>();
        fill(root1 , q);
        boolean flag = check(root2 , q);
        if(!flag) return flag;
        return q.isEmpty();
    }
    private void fill(TreeNode root , Queue<Integer> q){
        if(root.left == null && root.right == null) {
            q.offer(root.val);
            return;
        }
        if(root.left != null ) fill(root.left , q);
        if(root.right != null ) fill(root.right , q);
    }
    private boolean check(TreeNode root , Queue<Integer> q){
        if(root.left == null && root.right == null) {
            if(q.isEmpty()) return false;
            int x = q.poll();
            if(root.val != x) return false;
            return true;
        }
        boolean l = true , r = true;
        if(root.left != null ) l = check(root.left , q);
        if(!l) return l;
        if(root.right != null ) r = check(root.right , q);
        if(!r) return r;
        return true;
    }
}