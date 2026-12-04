package queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class printQueue {
    public static void main(String[] args) {
        Queue<Integer> st = new ArrayDeque<>();
                st.add(1);
                st.add(2);
                st.add(3);
                st.add(4);
                st.add(5);
                st.add(6);
                Queue<Integer> qu= new ArrayDeque<>();
                while(st.size()>0){
                    System.out.print( st.peek()+" ");
                     qu.add(st.poll());


                }
                 while (qu.size()>0){
                      st.add(qu.remove());
                 }


}
    }
