import java.util.ArrayList;
import java.util.List;

public class MinimumDistanceBetweenBST {

  public static class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }
 
static class Solution {
    List<Integer> list = new ArrayList<>();

    public int minDiffInBST(TreeNode root) {
        inorder(root);
        int arr[] = new int[list.size()-1];
        for(int i=0; i<list.size()-1; i++){
            arr[i] = list.get(i+1) - list.get(i);
        }
        return smaller(arr);
    }

    public int smaller(int arr[]){
        int min = Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            min = Math.min(arr[i], min);
        }
        return min;
    }

    public void inorder(TreeNode root){
        if(root == null) return;
        inorder(root.left);
        list.add(root.val);
        inorder(root.right);
    }
  }
  public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        Solution solution = new Solution();

        System.out.println(solution.minDiffInBST(root));
    }
}
