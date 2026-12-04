package queue;

import java.util.*;

public class reorderQueueInterleave1HafAnd2ndHlf {
    public static void main(String[] args) {
         Queue<Integer> q= new ArrayDeque<>();
          q.add(1);
           q.add(2);
           q.add(3);
           q.add(4);
           q.add(5);
           q.add(6);
            q.add(7);
             q.add(8);
            int n= q.size()/2;
        Stack<Integer>  st= new Stack<>();
        for (int i = 0; i <n ; i++) {
             st.push(q.remove());

        }
         while(st. size()>0){
              q.add(st.pop());
         }
         //
        for (int  i = 0;  i <n ;  i++) {
             st.push(q.remove());

        }
        System.out.println(q);
        System.out.println(st);
         while(st.size()>0){
             q.add(st.pop());
             q.add(q.remove());
         }

        System.out.println( q);
          while (q.size()>0){
              st.push(q.remove());

          }
           while(st.size()>0){
                q.add(st.pop());
           }
        System.out.println(q);

    }
}
