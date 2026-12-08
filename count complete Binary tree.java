//lc 222 t.c ->O((log n)^2) s.c ->O(log n)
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
    //int count = 0;
    public int countNodes(TreeNode root) {
        //brute
        // dfs(root);
        // return count;
        if(root == null) return 0;
        int left = getLeftHeight(root);
        int right = getRightHeight(root);
        if(left == right) return ((2<<(left))-1);
        else return countNodes(root.left)+countNodes(root.right)+1;
    }
    private int getLeftHeight(TreeNode root){
        int count = 0;
        while(root.left!=null){
            count++;
            root = root.left;

        }
        return count;
    }
     private int getRightHeight(TreeNode root){
        int count = 0;
        while(root.right!=null){
            count++;
            root = root.right;

        }
        return count;
    }


    //brute
    // private void dfs(TreeNode node){
    //     if(node == null) return;
    //     count++;
    //     dfs(node.left);
    //     dfs(node.right);
    // }
}
