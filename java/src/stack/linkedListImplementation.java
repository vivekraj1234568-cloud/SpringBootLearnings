package stack;

import java.sql.SQLOutput;

public class linkedListImplementation {
    public  static class Node{
        int val;
         Node next;
          Node (int val){
               this.val= val;

          }

    }

     public  static class Stack{
        Node head= null;
        int size=0;
        void  push(int x){
            Node temp= new Node(x);
            temp.next= head;
             head= temp;
             size++;
        }
         int pop(){
            if (head==null){
                System.out.println("Stack is empty");
                return -1;
            }
             int x= head.val;
              head= head.next;
              size--;
               return x;

         }
         int peek(){
             if (head==null){
                 System.out.println("Stack is empty");
                 return -1;
             }
             return head.val;

         }
          void  displayRec(Node h){
             if (h==null)return;
            displayRec( h.next);
              System.out.print(h.val+" ");


          }
           void  display(){
             displayRec( head);
               System.out.println();

           }


//          void  displayrev(){
//            Node temp= head;
//            while(temp!=null){
//                System.out.print(temp.val+" ");
//                temp=temp.next;
//
//            }
//              System.out.println();
//
//          }
           int size(){
             return size;
           }






     }


    public static void main(String[] args) {
        Stack st= new Stack();
        st.push(4);// 4
        st.display();
        st.push(5);// 4  5
        st.display();
        st.push(1);// 4 5 1
        st.display();
        System.out.println(st.size());// 3
        st.pop();
        st.display();// 10 55
        System.out.println(st.size());//2
        st.push(7);
        st.push(0);
        st.display();
        System.out.println(st.peek());

    }
}
