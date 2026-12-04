package trees;

import org.w3c.dom.css.CSSStyleDeclaration;

public class sumNode {
    public  static class Node {
        int val;
        Node left;
         Node right;
          Node(int val){
              this.val= val;

          }

    }


    public static void main(String[] args) {
         Node a= new Node(10);
        Node b= new Node(20);
        Node c= new Node(30);
        Node d= new Node(40);
        Node e= new Node(5);
        Node f= new Node(10);
        Node g= new Node(18);
         a.left=b;a.right=c;
          b.left=d; b.right=e;
          c.left=f;c.right=g;
           display(a);
        System.out.println();
        System.out.println( summ(a));




    }
    public  static   int summ( Node root){
         if (root == null ) return 0;
        return  root .val+ summ(root.left)+ summ(root.right);
    }

    public  static void display(Node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
         display(root.right);


    }
}
