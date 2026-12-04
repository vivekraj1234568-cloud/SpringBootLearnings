package stack;

import java.util.Stack;

public class printReverseStackRecursivly {
    public static  void  pushAtBottom(Stack<Integer> st ,int x){
        if (st.isEmpty()){
            st.push(x);
            return;
        }
         int top= st.pop();
        pushAtBottom(st,x);
        st.push(top);
    }
     public static void  reversestack(Stack<Integer> st){
          if ( st.isEmpty()){
               return;
          }

         int top= st.pop();
           reversestack(st);
          pushAtBottom(st,top);

     }
    public static void main(String[] args) {
        Stack<Integer> st= new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);

//        System.out.println(" before reverse: "+st);
//
//
//         reversestack(st);
//
//
//        System.out.println(st.peek());
//
//        System.out.print("After reverse:"+st);
        System.out.println(st.peek());
         Stack<Integer> gt=  new Stack<>();
         while(st.size()>0){
             gt.push(st.pop());

         }
        Stack<Integer> rt=  new Stack<>();
         while(gt.size()>0){
             rt.push(gt.pop());

         }
        while(rt.size()>0){
            st.push(rt.pop());
        }
        System.out.println( st);
        System.out.println(st.peek());
    }
}
