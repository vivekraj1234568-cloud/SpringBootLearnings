package queue;

import java.sql.SQLOutput;
import  java.util. Deque;
import java.util.LinkedList;

public class duque {
    public static void main(String[] args) {
        Deque<Integer> st= new LinkedList<>();
        st.add(1);
        st.add(2);
        st.add(3);
        st.add(4);
        st.add(5);
        System.out.println(st);
        st.addFirst(10);
        System.out.println(st);
         st.addLast(90);
        System.out.println(st);
         st.removeFirst();
        System.out.println(st);
        st.removeLast();
        System.out.println(st);


        System.out.println(st.getFirst());
        System.out.println(st.getLast());
//         st.removeAll(st);
//        System.out.println(st);
 st.removeFirstOccurrence(66);
        System.out.println(st);
    }
}
