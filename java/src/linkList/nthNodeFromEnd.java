package linkList;

 class  listNode {
     int data ;
     listNode next;
     listNode( int data){
         this .data= data;
     }

 }

public class nthNodeFromEnd {
     public  static void  print(listNode head) {
         listNode temp = head;
         while (temp != null) {
             System.out.print(temp.data+" ");
             temp = temp.next;
         }
         System.out.println();
     }
     public static listNode nthnode(listNode head,int n){
         int size=0;
         listNode temp= head;
         while(temp!=null) {
             size++;
             temp=temp.next;

         }
         temp= head;
         int m= size-n+1;
         for (int i = 1; i <=m-1; i++) {
        temp= temp.next;


         }
         return temp;
     }
     public  static listNode nth2( listNode head,int x){
         listNode slow= head;
         listNode fast= head;
         for (int i = 1; i <=x ; i++) {
             fast= fast.next;
         }
         while(fast!=null){
             slow=slow.next;
             fast= fast.next;
         }
         return slow;
     }
     public  static  listNode nthDeleteFromEnd(listNode head,int x){
         listNode slow=head;
         listNode fast= head;
         for (int i = 1; i <= x ; i++) {
             fast= fast.next;

         }
         if (fast== null){
             head=head.next;
             return head;

         }
         while(fast.next!=null){
             slow=slow.next;
             fast=fast.next;
         }
         slow.next=slow.next.next;
         return head;
     }
         public static void main (String[]args){
             listNode node = new listNode(10);
             listNode node1 = new listNode(20);
             listNode node2 = new listNode(30);
             listNode node3 = new listNode(90);
             listNode node4 = new listNode(40);
             listNode node5 = new listNode(50);
             listNode node6 = new listNode(60);
             listNode node7 = new listNode(98);
             listNode node8 = new listNode(13);
             node.next = node1;
             node1.next = node2;
             node2.next = node3;
             node3.next = node4;
             node4.next = node5;
             node5.next = node6;
             node6.next = node7;
             node7.next=node8;

         }
     }

