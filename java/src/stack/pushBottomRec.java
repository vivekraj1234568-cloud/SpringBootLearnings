package stack;

import java.util.Stack;

public class pushBottomRec {
     public  static void  pushBotRec(Stack<Integer> st,int x){
         if (st.size()==0) return;
          int top=st.pop();
          pushBotRec(st,x);
          if (st.isEmpty()){
              st.push(x);
          }
          st.push(top);

     }

    public static void main(String[] args) {
        Stack<Integer> st= new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
         pushBotRec(st,34);
        System.out.println( st);
        System.out.println(st.peek());
    }
}
