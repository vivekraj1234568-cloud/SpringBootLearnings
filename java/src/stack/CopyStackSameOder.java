package stack;

import java.util.Stack;

public class CopyStackSameOder {
    public static void main(String[] args) {
         Stack<Integer> st= new Stack<>();
        st.push(10);
        st.push(23);
        st.push(34);
        st.push(90);
        st.push(45);
        System.out.println(st.peek()
        );
        System.out.println(st);
        Stack<Integer> gt= new Stack<>();
         while(st.size()>0){
             gt.push(st.pop());

         }
        System.out.println(gt);
        Stack<Integer> rt= new Stack<>();
        while(gt.size()>0){
            rt.push(gt.pop());

        }
        System.out.println(rt);

    }
}
