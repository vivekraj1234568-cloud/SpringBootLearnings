package dublyLinkList;

public class dublyLL {
     public   static class  Node {
         int val;
         Node next;
         Node pervious;
         Node(int val){
           this.val=val;


         }


    }
    public static void  print(Node head){
         Node temp= head;
         while(temp!=null){
             System.out.print(temp.val+" ");
              temp= temp.next;
         }
        System.out.println();
    }

    public static void  dispayrev(Node tail) {
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.pervious;
        }
        System.out.println();
    }
        public  static void display(Node  random){
         Node temp= random;
         while(temp.pervious!=null){
             temp= temp.pervious;
         }
            while (temp!=null) {
                System.out.print(temp.val+" ");
                 temp=temp.next;
            }
            System.out.println();

        }
         public static Node insertAtHead(Node head ,int x){
         Node t= new Node(x);
         t.next= head;
         head.pervious = t;
         head=t;

         return head;


         }
         public static void insertAtTail(Node head, int x){
         Node temp=  head;
          while (temp.next!=null){
              temp= temp.next;
          }
          Node t=new Node(x);
          temp.next=t;
          t.pervious=temp;

         }
         public static void insertAtIndx(Node head, int indx,int x){
         Node s=head;
         for (int i=0;i<indx-1;i++){
             s= s.next;
         }
          Node r=s.next;
         Node t=new Node(x);
         s.next=t;
         t.pervious=s;
         t.next=r;
         r.pervious=t;
         }
public static Node deleteAtHead(Node head){
         if (head== null ){
             return null;
         }
         if(head.next== null){
             return null;

         }
         head= head.next;
         head.pervious=null;
          return head;
}

public static Node deleteAtTail(Node head){
         Node temp= head;
         while (temp.next!= null){
             temp= temp.next;

         }
          temp= temp.pervious;
         temp.next=null;
         return head;
}
public  static  void deleteAtIndx(Node head ,int indx){
         Node temp= head;
    for (int i = 0; i <indx -1; i++) {
        temp= temp.next;


    }
     temp.next=temp.next.next;
    temp.next.pervious=temp;

}


    public static void main(String[] args) {
         Node a= new Node(2);
        Node b= new Node(4);
        Node c= new Node(23);
        Node d= new Node(32);
        Node e= new Node(10);
        Node f= new Node(90);
        a.next=b;
        a.pervious=null;
        b.next=c;
        b.pervious=a;
        c.next=d;
        c.pervious=b;
        d.next=e;
        d.pervious=c;
        e.next=f;
        e.pervious=d;
        f.next=null;
        f.pervious=e;
//         print(a);
//        dispayrev(f);
//        display(c);
//         Node  newHead= insertAtHead(a,78);
//         print(newHead);
//        insertAtTail(a,1000);
//       print(a);
//        insertAtIndx(a,3,9999);
//     a=deleteAtHead(a);
//        print(a);
//   deleteAtTail(a);
//   print(a);
deleteAtIndx(a,4);
        print(a);

    }
}
