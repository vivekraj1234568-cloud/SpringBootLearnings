package stack;

import java.util.Stack;

public class basicInStack {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(10);
        st.push(23);
        st.push(34);
        st.push(90);
        st.push(45);


        System.out.println(st);
        System.out.println( st.peek());
        System.out.println(st.size());
        while(st.size()>2){
            st.pop();
        }
        System.out.println(st.peek());
        System.out.println(st.size());
    }
}
