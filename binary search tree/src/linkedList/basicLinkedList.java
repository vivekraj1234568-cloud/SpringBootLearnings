package linkedList;
 class node{
      node next;
       int val;
        node( int val){
             this.val= val;
        }
 }

public class basicLinkedList {
     public static void main ( String[] args){
          node a= new node( 33);
           node b= new node(16);
            node c= new node(89);
             node d= new node(56);
              node e= new node( 47);
               a.next=b;
                b.next=c;
                c.next=d;
                d.next=e;
//         System.out.println(a); // this is print address
//         System.out.println(a.val); // this is print value;
//         System.out.println(a.next.next.next.val);
       //print(a);
           recursivelyprint(a);

     }
//      public  static void print (node head) {
//      node temp= head;
//       while(temp!=null){
//           System.out.println(temp.val);
//            temp= temp.next;
//       }
//      }
       public  static  void  recursivelyprint( node head){
          if( head==null) return;
          System.out.println(head.val);
            recursivelyprint(head.next);
       }
}
