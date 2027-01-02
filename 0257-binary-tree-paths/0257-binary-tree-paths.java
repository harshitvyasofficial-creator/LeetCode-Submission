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

    List<String> arr;

    public void insert(TreeNode root , String str){
        if(root==null){
            return;
        }
        if(root.left==null && root.right==null){
            str+=root.val;
            arr.add(str);
        }
        str = str + root.val + "->";
        insert(root.left,str);
        insert(root.right,str);
    }


    public List<String> binaryTreePaths(TreeNode root) {
        arr = new ArrayList<>();
        insert(root,"");
        return arr;
    }
}