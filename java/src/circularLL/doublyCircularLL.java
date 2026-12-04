package circularLL;



public class doublyCircularLL {
public static class Node{
    int val;
    Node next;
     Node prev;
    Node(int val){
        this.val= val;
    }
}
 public   static void print(Node head){
     if (head == null) return;
    Node  temp= head .next;
     System.out.println( head.val);
      while(temp!= head){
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
        a.prev=f;
        b.next=c;
        b.prev=a;
        c.next=d;
        c.prev=b;
        d.next=e;
        d.prev=c;
        e.next=f;
        e.prev=d;
        f.next=a;
        f.prev=e;
print(a);
    }
}
