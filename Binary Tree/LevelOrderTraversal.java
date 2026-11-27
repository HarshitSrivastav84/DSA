import java.util.LinkedList;
import java.util.Queue;
public class LevelOrderTraversal {
  class Node {
    int val;
    Node left;
    Node right;

    public Node(int val) {
      this.val = val;
    }
  }

  public static void LevelOrder(Node root, int level) {
    if(root == null) return;
    if(level == 1){
      System.out.print(root.val + " -> ");
    }else{
      LevelOrder(root.left, level-1);
      LevelOrder(root.right, level-1);
    }
  }

  public static void BFS(Node root){    // Iterative
    Queue<Node> q = new LinkedList<>();
    if(root!=null) q.add(root);
    while(q.size()>0){
      Node temp = q.peek();
      if(temp.left != null) q.add(temp.left);
      if(temp.right != null) q.add(temp.right);
      System.out.print(temp.val + " ");
      q.remove();
    }
  }

  public static void main(String[] args){
    LevelOrderTraversal tree = new LevelOrderTraversal();
    Node root = tree.new Node(1);
    Node a = tree.new Node(2);
    Node b = tree.new Node(3);
    root.left = a;
    root.right = b;
    Node c = tree.new Node(4);
    Node d = tree.new Node(5);
    a.left = c;
    a.right = d;
    b.left = tree.new Node(6);
    b.right = tree.new Node(7);
    // LevelOrder(root, 3);
    BFS(root);
  }
}
