package queue;

public class circularQueueLL {
     public static class Node{
         int val;
         Node next;
         Node (int val){
             this.val= val;

         }
         public  static class CQL{
             Node head=null;
             Node tail=null;
             int size=0;
             public void add(int x){
                 Node temp= new Node(x);
                 if (size==0){
                      head= tail= temp;
                 }
                  else {
                      tail.next= temp;
                      tail= temp;
                 }
             }
         }

     }
    public static void main(String[] args) {


    }
}
