package trees;

public class projuctOfTreeNode {
     public  static class node {
         int val;
          node left;
           node right;
            node(int val){
                this.val=val;
            }
     }
    public static void main(String[] args) {
          node a=new node(1);
           node b= new node(2);
            node c= new node(3);
             node d= new node(4);
              node e= new node(5) ;
              node f= new node(6);
                a.left=b;
                 a.right=c;
                  b.left= d;
                  b.right= e;
                   c.left=f;
        System.out.println(prod(a));
    }
     public  static int prod(node root){
          if (root==null) return 1;
         return root .val* prod(root.left)* prod(root.right);
     }
}
