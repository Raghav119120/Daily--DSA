//lc 230 t.c and s.c ->O(n)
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
    int count = 0;
    int ans = 0;
    public int kthSmallest(TreeNode root, int k) {
        inorder(root,k);
        return ans;
    }
    private void inorder(TreeNode node,int k){
        
        if(node == null){
            return;
        }

        inorder(node.left,k);
        count++;
        //inorder(node.right);
        if(count == k){
            ans = node.val;
            return;
        }
        if(count<k){
            inorder(node.right,k);
        }
    }
}
