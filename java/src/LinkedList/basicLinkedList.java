package LinkedList;

import trees.sumNode;

class node{
      int val;
       node next;
        node(int val){
             this.val=val;
        }
 }

public class basicLinkedList {
      public static void main(String [] args) {
          node a = new node(1);
          node b = new node(2);
          node c = new node(3);
          node d = new node(4);
          node e = new node(5);
          node f = new node(6);
          node g = new node(7);
          node h = new node(8);
          System.out.println(a.val);
          System.out.println(a);
           a.next=b;
           b.next=c;
           c.next=d;
           d.next=e;
           e.next=f;
           f.next=g;
           g.next=h;
          recurcivelyPrint(a);

      }
//    public static void  print(node head){
//        node  temp= head;
//        while(temp!=null){
//            System.out.println(temp.val);
//            temp=temp.next;
//        }
//    }
     public  static void recurcivelyPrint (node head){
           if(head==null) return;
         System.out.println(head.val);
         recurcivelyPrint(head.next);

     }
       // public  static void print(node head)
}
