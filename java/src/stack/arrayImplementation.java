package stack;

import java.util.Stack;

public class arrayImplementation {
     public static   class Stack{
         int[] arr= new int[5];
         int indx=0;
         void push(int x){
              if (isFull()){
                  System.out.println("Stack is full");

              }
             arr[indx]= x;
             indx++;
         }
         int peek(){
             if (indx==0){
                 System.out.println("Stack is empty");
                 return -1;
             }
              return arr[indx-1];
         }
          int pop(){
             if (indx==0) return 0;
             int top= arr[indx-1];
               arr[indx-1]=0;
               indx--;
               return top;
          }
void display(){
    for (int i = 0; i <=indx-1 ; i++) {
        System.out.print(arr[i]+" ");

    }
    System.out.println();
}
 int size(){
             return indx;
 }

 boolean isEmpty(){
             if (size()==0) return true;
             else return false;
 }

 boolean isFull(){
             if (indx==arr.length) return true;
             else  return false;
 }
  int capacity(){
              return arr.length;
  }


    }
    public static void main(String[] args) {
        Stack st= new Stack();
         st.push(10);
        st.display();
         st.push(55);
        st.display();
          st.push(89);
        st.display();
        System.out.println(st.size());
          st.pop();
         st.display();
        System.out.println(st.size());
         st.push(39);
         st.push(12);
        System.out.println(st.isEmpty());
        System.out.println(st.isFull());
        System.out.println(st.capacity());



    }
}
