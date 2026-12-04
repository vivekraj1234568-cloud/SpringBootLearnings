package binarySearchTree;

import java.awt.geom.QuadCurve2D;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class construct {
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
        String [] a= {"50","20","60","17","34","55","89","10","","28","","","","70","",""};
        node root= constructbfs(a);
        List<Integer> ans= new ArrayList<>();
         inorder(root,ans);
         int val=17;
          int indx=-1;
        for (int i = 0; i <ans.size() ; i++) {
            if (ans.get(i)== val) {
                indx = i;
                break;

            }
        }
        int pred= ans.get(indx-1);
        int succ= ans.get(indx+1);
        System.out.println(pred);
         System.out.println(succ);



    }
     public  static  void  inorder(node root, List<Integer> ans){
         if(root== null)  return;
         inorder(root.left, ans);
         ans.add(root.val);
          inorder(root.right, ans);
    }
}
