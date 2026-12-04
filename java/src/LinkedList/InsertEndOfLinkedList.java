package LinkedList;
  class sll{
       node head;
        node tail;
          int size;
          void insertValue(int val){
               node temp= new node( val);
               if(head==null) head=tail=temp;
                else {
                   tail.next= temp;
                      tail= temp;
               }
                 size++;
          }
           void display(){
                node temp= head;
                  while( temp!= null){
                      System.out.print(temp.val+" ");
                       temp = temp.next;
                  }
               System.out.println();
           }
            void size(){
                System.out.println(size);
            }
              void  insertHead(int val){
               node temp2= new node(val);
                if(head==null) head=tail= temp2;
                 else {
                      temp2.next=head;
                        head= temp2;
                }
                  size++;
             }
              void insert(int idx, int val){
               if( idx==0){
                   insertHead(val);
               }
                if(idx==size){
                     insertValue(val);
                }
                 if(idx<0 || idx>size)  {
                     System.out.println("invalid idx");
                 }
                  node temp= new node(val);
                  node x= head;
                  for (int i = 1; i <idx-1 ; i++) {

                      x=x.next;
                  }
                   temp.next=x.next;
                  x.next=temp;
                   size++;

              }
               int get(int idx) throws Error{
               if( idx==size-1) return tail.val;
               if(idx>size|| idx<0){
                     throw new Error("Invalid  index");
                }
                 node temp= head;
                   for (int i = 0; i <idx ; i++) {
                        temp= temp.next;

                   }
                    return temp.val;
               }
                void set(int idx, int val) throws Error{
               if(idx== size-1) {
                tail.val=val;
               }
               if( idx>size || idx<0){
                    throw new Error("invalid index");
                }
               node temp= head;
                    for (int i = 0; i < idx; i++) {
                         temp=temp.next;

                    }
                    temp.val=val;
                }
                 void deleteAtHead()  throws Error {
               if(head== null) throw new Error("list is empty");
               head= head.next;
                size--;

                 }
                 void delete(int idx) throws  Error{
               if(idx==0){
                   deleteAtHead();
                    return;
               }
               if (idx<0 || idx>size){
                   throw new Error("invalid index");

               }
                node temp= head;
                     for (int i = 0; i <idx -1; i++) {
                         temp= temp.next;

                     }
                      if(temp.next==tail) tail=temp;
                     temp.next= temp.next.next;
                     size--;
                 }


  }
public class InsertEndOfLinkedList {
    public static void main(String[] args) {
         sll list = new sll();
          list.insertValue(23);
           list.insertValue(78);
            list.insertValue(89);
             list.insertValue(78);
       list.display();
        list.size();
         list.insertHead(12);
          list.display();

 list.insert(3,100);
  list.display();
        System.out.println(list.get(2));
         list.set(1,99);
          list.display();
          list.deleteAtHead();
         list.display();
         list.delete(3);
         list.display();

    }
}
