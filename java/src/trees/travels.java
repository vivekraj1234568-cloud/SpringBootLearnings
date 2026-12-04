package trees;

import java.sql.SQLOutput;

public class travels {
     public static  class node{
         int val;
          node left;
          node right;
           node (int val){
                this.val= val;
           }
     }
    public static void main(String[] args) {
          node a= new node(1);
           node b= new node(2);
             node c= new node(3);
              node d= new node(4);
                node e= new node(5);
                 node f= new node(6);
                  node g= new node(7);
                    a.left=b; a.right=c;
                     b.left=d;b.right= e;
                      c.left=f; c.right=g;
        System.out.print ("preorder : ");
        preoder(a);
        System.out.println();
        System.out.print("inorder: ");
        inorder(a);
        System.out.println();
        System.out.print("postoder: ");
        postorder(a);

    }
     public  static void preoder(node root){
         if ( root== null) return;
         System.out.print(root.val+" ");
          preoder(root.left);
           preoder(root.right);
     }
    public  static void inorder(node root){
        if ( root== null) return;
        inorder(root.left);
        System.out.print(root.val+" ");
        inorder(root.right);
    }
    public  static void postorder(node root){
        if ( root== null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }
}
