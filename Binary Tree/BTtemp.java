public class BTtemp {

  public static class Node{
    int val;
    Node left;
    Node right;

    public Node(int val){
      this.val = val;
    }
  }

  public static void display(Node root){
    if(root == null) return;
    System.out.print(root.val + " -> ");
    display(root.left);
    display(root.right);
  }

  public static int size(Node root){
    if(root == null) return 0;
    return 1 + size(root.left) + size(root.right);
  }

  public static int sum(Node root){
    if(root == null) return 0;
    return root.val + sum(root.left) + sum(root.right);
  }

  public static int maxHai(Node root){
    if(root == null) return Integer.MIN_VALUE;
    return Math.max(root.val, Math.max(maxHai(root.left), maxHai(root.right)));
  }
  
  public static void main(String[] args) {
    Node root = new Node(1);
    Node a = new Node(2);
    Node b = new Node(3);
    root.left = a;
    root.right = b;
    Node c = new Node(4);
    Node d = new Node(5);
    a.left = c;
    a.right = d;
    b.left = new Node(6);
    b.right = new Node(7);
    // display(root);
    System.out.println("Size of the binary tree: " + size(root));
    System.out.println("Sum of the binary tree: " + sum(root));
    System.out.println("Maximum value in the binary tree: " + maxHai(root));
  }
}
