package stack;

import java.util.Stack;

public class practes {
    public static void main(String[] args) {
        Stack <Integer>  st= new Stack<>();
         st.push(12);
         st.push(45);
         st.push(89);
         st.push(90);
         st.push(24);
        System.out.println(st);
        System.out.println(st.peek());

//          for(int i=0; i<st.size(); i++){
//              System.out.println(st.get(i));
//          }
          while(st.size()>2){
               st.pop();
          }
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.size());
    }
}
