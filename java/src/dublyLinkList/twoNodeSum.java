package dublyLinkList;

public class twoNodeSum {
     public  static class Node{
         int val;
         Node next;
          Node previ;
          Node (int val){
               this.val=val;

          }

          public  static void twoSum(Node head){
              Node h= head;
              Node t=head;
              int target=30;
              while(t.next!=null){
                  t= t.next;
              }
              while (h.val<t.val) {
                  if (h.val + t.val == target) {
                      System.out.println(h.val + " " + t.val);
                      break;

                  } else if (h.val+t.val>target) t=t.previ;
                  else h=h.next;
              }

          }
          public  static void  main(String[] args){
               Node a=new Node(2);
               Node b= new Node(10);
               Node c= new Node(15);
               Node d= new Node(20);
               Node e= new Node(80);
               Node f= new Node(100);
              a.next=b;
              a.previ=null;
              b.next= c;
              b.previ=a;
              c.next= d;
              c.previ=b;
              d.next=e;
              d.previ=c;
              e.next= f;
              e.previ=d;
              f.next=null;
              f.previ=e;
              twoSum(a);
          }
     }
}
