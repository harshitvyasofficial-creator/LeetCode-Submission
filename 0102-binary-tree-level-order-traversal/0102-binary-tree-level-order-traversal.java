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
    public static List<List<Integer>> arr = new ArrayList<>();
    public static List<Integer> lst = new ArrayList<>();

    public static void fun(TreeNode root){
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        queue.add(null);
        while(!queue.isEmpty()){
            TreeNode newNode = queue.remove();
            if(newNode == null){
                arr.add(new ArrayList<>(lst));
                if(queue.isEmpty()){
                    break;
                }else{
                    lst.clear();
                    queue.add(null);
                }
            }else{
                lst.add(newNode.val);
                if(newNode.left != null){
                    queue.add(newNode.left);
                }
                if(newNode.right != null){
                    queue.add(newNode.right);
                }

            }
        }
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        arr.clear();
        lst.clear();
        if(root == null) return arr;
        fun(root);
        return arr;
    }
}