package binaryTree;

public  class inorderTarversal {
      public   static  class node {
          node left;
           node right;
            int val;
             node(int val){
                  this.val= val;
             }
     }
    public static void main(String[] args) {
         node a= new node(20);
          node b= new node(24);
           node c = new  node(30);
            node d= new node(45);
             node e= new node(89);
              node f= new node(90);
               node g= new node(23);
                a. left= b; a.right=c;
                 b.left=d;b.right=e;
                  c.left=f; c.right=g;
                   print(a);


    }
     public static void print( node  root){
          if (root== null) return;
          print(root.left);
           print(root.right);
         System.out.print(root.val+" ");


     }
}
