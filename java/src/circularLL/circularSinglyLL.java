package circularLL;

import dublyLinkList.dublyLL;

public class circularSinglyLL {
     public  static  class Node{
         int val;
         Node next;
         Node(int val){
             this.val= val;
         }

     }
     public  static void print(Node head) {
         Node temp= head.next;
         System.out.println( head.val);
          while(temp!=head){
              System.out.println( temp.val);
               temp= temp.next;
          }
     }
     public static void main(String[] args) {
        Node a= new Node(2);
        Node b= new Node(4);
        Node c= new Node(23);
        Node d= new Node(32);
        Node e= new Node(10);
        Node f= new Node(90);
         a.next=b;
         b.next=c;
         c.next=d;
         d.next=e;
         e.next=f;
         f.next=a;
          print(a);
    }
}
