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
    
    public void insert(TreeNode root, ArrayList arr){
        if(root == null) return;
        if(root.left == null && root.right == null) arr.add(root.val);
        insert(root.left,arr);
        insert(root.right,arr);
    }

    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> ar1 = new ArrayList<>();
        ArrayList<Integer> ar2 = new ArrayList<>();
        
        insert(root1, ar1);
        insert(root2, ar2);

        return ar1.equals(ar2);
    }
}