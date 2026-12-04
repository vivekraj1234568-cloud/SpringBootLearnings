package binarySearchTree;


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class predSucc {
     static int pred=-1;
      static  int succ= -1;
       static  node temp=null;
        static  boolean flag= false;
    public static class node {
         int val;
         node left;
          node right;
           node(int val){
                this.val=val;
           }
    }
     public  static node constructbfs(String[] arr){
         int x= Integer.parseInt(arr[0]);
          int n= arr.length;
           node root= new node(x);
         Queue<node> q= new LinkedList<>();
         q.add(root);
         int i=1;
         while(i<n-1){
             node temp= q.remove();
             node left=new node(10);
             node right= new node(100);
              if (arr[i].equals("")) left=null;
              else{
                  int l= Integer.parseInt((arr[i]));
                  left.val=l;
                  q.add(left);

              }
               if (arr[i+1].equals("")) right= null;
               else{
                   int r=Integer.parseInt(arr[i+1]);
                   right.val=r;
                   q.add(right);

               }
               temp.left=left;
               temp.right= right;
               i+=2;
         }
          return root;
     }
    public static void main(String[] args) {
        String [] a= {"50","30","70","20","40","60","80"};
        node root= constructbfs(a);
         int val=50;
         inorder(root,val);
        System.out.println(pred);
        System.out.println(succ);





    }
     public  static  void  inorder(node root, int val){
         if(root== null)  return;
         inorder(root.left, val);
         if (temp==null) temp=root;
         else {
             if (root.val == val) {
                 pred = temp.val;
                 flag = true;
             }
             else if (root.val > val && flag == true) {
                 succ = root.val;
                 flag = false;
             } else {
                 temp = root;
             }
         }
          inorder(root.right,val);
    }
}