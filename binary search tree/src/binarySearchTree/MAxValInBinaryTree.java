package binarySearchTree;

public class MAxValInBinaryTree {
     public  static class node {
          int  val;
           node left;
            node right;
             node (int val){
                  this.val= val;

             }

     }
    public static void main(String[] args) {
          node a= new node (10);
           node b= new node (5);
            node c= new node (15);
             node d= new node(2);
              node e= new node (8);
               node f= new node(12);
                node g= new node (19);
                 a.left=b; a.right=c;
                  b.left=d;b.right=e;
                   c.left=f; c.right=g;

        System.out.println( max(a));

    }
//     public  static  void  print (node root){
//          if (root==null) return;
//         System.out.print(root.val+" ");
//          print(root.left);
//           print(root.right);
//
//
//     }

      public static  int   max( node root){
           while(root. right!= null){
                root=root.right;

           }
           return  root.val;

      }


    }

