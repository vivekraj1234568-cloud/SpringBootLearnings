package stack;

import java.util.Stack;

public class popAtBottom {
     public  static  void popButtom(Stack<Integer> st,int indx){
         Stack<Integer> rt= new Stack<>();
         while(st.size()>indx){
             rt.push(st.pop());

         }
         st.pop();
          while(rt.size()>0){
              st.push(rt.pop());
          }

     }
    public static void main(String[] args) {
        Stack<Integer> st= new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);
        int indx=3;

//         Stack<Integer> gt= new Stack<>();
//         while (st.size()>1){
//             gt.push(st.pop());
//         }
//st.pop();
//          while(gt.size()>0){
//              st.push(gt.pop());
//          }
//        System.out.println( st);
         popButtom(st,indx);
        System.out.println(st);
    }
}
