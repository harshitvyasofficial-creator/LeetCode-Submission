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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> arr = new ArrayList<>(); 
        if(root == null) return arr;

        q.add(root);
        while(!q.isEmpty()){
            ArrayList<Integer> arr2 = new ArrayList<>();
            int y = q.size();
            for(int i = 0; i < y; i++){
                TreeNode x = q.remove();
                arr2.add(x.val);
                if(x.left != null){
                    q.add(x.left);
                }
                if(x.right != null){
                    q.add(x.right);
                }
            }
            arr.add(arr2);
        }

        return arr;

    }
}