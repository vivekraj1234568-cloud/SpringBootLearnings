package trees;

public class findTheProductNonZeroElm {
     public static class node{
          int val;
           node left ;
            node right;
            node (int val){
                 this.val= val;
            }
     }
    public static void main(String[] args) {
          node a= new node(10);
           node b= new node(30);
            node c= new node(0);
             node d= new node(50);
              node e= new node(0);
              node f= new node(9);
              node g= new node(0);

               a.left= b; a.right= c;
                b.left=d; b.right=e;
                 c.left=f; c.right=g;
        System.out.println(prod(a));

    }
     public static int prod( node root) {
         if (root == null) return 1;
         int left= prod(root.left);
           int right= prod(root.right);
         if (root.val== 0){
              return left* right;
         }
         return  root. val* left* right;
     }
}
