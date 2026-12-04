package linkList;

public interface reversLinkedlist {
     public  static  class node {
         int val;
         node next;
         node (int val){
             this.val= val;

         }
     }
      public static node  reverse(node head){
         if (head.next == null) return head;
         node  newHead= reverse(head.next);
          head.next.next= head;
         head.next= null;
            return newHead;
      }
//       public  static void recurvely( node  head){
//         if (head== null) return;
//           System.out.print( head.val+" ");
//            recurvely(head.next);
//           System.out.println();
//       }

     public  static  void display( node head){
         node temp= head;
         while(temp!= null){
             System.out.print(temp. val+" ");
              temp= temp.next;
         }
         System.out.println();

     }
    public static void main(String[] args) {
         node a= new node(23);
        node  b= new node(3);
        node c= new node(43);
        node d= new node(53);
        node e= new node(43);
        node f= new node(98);
a.next=b;
b.next= c;
c.next=d;
d.next= e;
e.next= f;
// display(a);
         display(a);
        a= reverse(a);
         display( a);
    }
}
