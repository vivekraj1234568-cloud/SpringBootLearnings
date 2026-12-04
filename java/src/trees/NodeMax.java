package trees;

import java.lang.reflect.Member;

public class NodeMax {
     public   static class  node{
         int val;
          node left;
           node right;
            node (int val){
                 this.val= val;

            }

     }
    public static void main(String[] args) {
          node a= new node(4);
          node b= new node(5);
           node c= new node(9999);
            node d= new node(39);
             node e= new node(1);
              node  f= new node(100);
               a.left= b;
               a. right=c;
                b.left=d;
                b.right=e;
                 c.right= f;
        System.out.println("min element of the node = "+min(a));
        System.out.println("size of element in the trees = "+size(a));
        System.out.println("levels of the tree = "+levels(a));


    }
     public  static  int min(node root){
           if (root== null) return Integer.MAX_VALUE;
           int a= root.val, b= min(root.left) ,c= min(root.right);
            return Math.min(a ,Math.min(b,c));
     }
     public  static  int size(node root){
          if (root== null) return 0;
          return 1+ size( root.left)+ size(root. right);
     }
      public  static  int levels(node root){
          if (root== null) return 0;
          return 1+ Math.max(levels(root.left), levels(root.right));
      }
}
