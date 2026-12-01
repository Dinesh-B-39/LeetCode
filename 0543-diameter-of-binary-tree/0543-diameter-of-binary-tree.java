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
    int res=0;
    public int check(TreeNode root)
    {
        if(root==null)
        {
            return 0;
        }
        int p1=0;
        int p2=0;
        if(root.left!=null)
        {
            p1=1+check(root.left);
        }
        if(root.right!=null)
        {
            p2=1+check(root.right);
        }
        res=Math.max(res,p1+p2);
        return Math.max(p1,p2);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        check(root);
        return res;
    }
}