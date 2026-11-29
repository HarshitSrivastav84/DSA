import java.util.ArrayList;
import java.util.List;

public class BinaryTreePath {
  static class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(){}
    TreeNode(int val){
      this.val = val;
    }
    TreeNode(int val, TreeNode left, TreeNode right){
      this.val = val;
      this.left = left;
      this.right = right;
    }
  }

  public static List<String> binaryTreePaths(TreeNode root){
    List<String> paths = new ArrayList<>();
    helper(root, "", paths);
    return paths;
  }

  public static void helper(TreeNode root, String path, List<String> paths){
    if(root == null) return;
    if(root.left == null && root.right == null){
      path = path + root.val;
      paths.add(path);
      return;
    }
    helper(root.left, path + root.val + "->", paths);
    helper(root.right, path + root.val + "->", paths);
  }

  public static void main(String[] args){
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.right = new TreeNode(3);
    root.left.right = new TreeNode(5);

    System.out.println(binaryTreePaths(root));
  }
}
