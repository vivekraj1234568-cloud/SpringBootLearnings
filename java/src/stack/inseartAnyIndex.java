package stack;

import java.util.Stack;

public class inseartAnyIndex {
    public static void main(String[] args) {
        Stack<Integer> st= new Stack<>();
        st.push(10);
        st.push(23);
        st.push(34);
        st.push(90);
        st.push(45);
        System.out.println( st);
        int x= 50;
        int indx=2;
        Stack<Integer> rt= new Stack<>();
         while(st.size()>2){
             rt.push(st.pop());
         }
st.push(x);
         while(rt.size()>0){
             st.push(rt.pop());

         }
        System.out.println(st);
    }
}
