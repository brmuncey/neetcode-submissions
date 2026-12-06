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
    public boolean isValidBST(TreeNode root) {
        return validate(root, Integer.MAX_VALUE, Integer.MIN_VALUE);
    }

    private boolean validate(TreeNode node, int min, int max){
        if(node == null) return true;
        if(node.val >= min) return false;
        if(node.val <= max) return false;
        return validate(node.left, node.val, max) && validate(node.right, min, node.val);
    }
}
