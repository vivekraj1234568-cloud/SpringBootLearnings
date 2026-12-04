package queue;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class startingKnthEleRoteted {
    public static void main(String[] args) {
        Queue<Integer> q= new ArrayDeque<>();
         int k= 3;
         q.add(1);
         q.add(2);
         q.add(3);
         q.add(4);
         q.add(5);
        System.out.println(q);// 1 2 3 4 5 and i want to  output 3 2 1 4 5
        Stack<Integer> st= new Stack<>();
        for (int i = 0; i <k ; i++) {
             st.push(q.remove());

        }
         while(st.size()>0){
             q.add(st.pop());
         }
        for (int i = 0; i <q.size()-k ; i++) {
             q.add(q.remove());

        }
        System.out.println(q);
    }
}
