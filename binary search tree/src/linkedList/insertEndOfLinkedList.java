package linkedList;
 class sll{
      node head;
       node tail;
        int size;
        void insertValue(int val){
             node temp= new node(val);
             if( head==null) head= tail=temp;
             else {
                  tail.next= temp;
                   tail= temp;
             }
              size++;
        }
         void display (){
              node temp=head;
               while(temp!= null){
                   System.out.println(temp.val+" ");
                    temp= temp.next;
               }
             System.out.println();
         }
          void  size (){
              System.out.println(size);
          }
 }
public class insertEndOfLinkedList {
    public static void main(String[] args) {
        sll  list= new sll();
         list.insertValue(12);
          list.insertValue(78);
          list.insertValue(58);
          list.display();
    }
}
