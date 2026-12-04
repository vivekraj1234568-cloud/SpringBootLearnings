package trees;

public class displayTrees {
    public  static class Node {
        int val;
       Node left;
        Node right;
        Node (int val){
            this.val= val;
        }
    }
    public static void main(String[] args) {
       Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
       Node d = new Node(4);
       Node e = new Node(5);
        Node f = new Node(6);
        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.right = f;
        Node g= new Node(50);
         Node h= new Node(90);
         e.left=g;
         e.right=h;
display(a);
    }

     private  static void display( Node root){
        if (root==null) return ;
        display(root.left);
         System.out.print(root.val+" ");
          display(root.right);

     }
    }
