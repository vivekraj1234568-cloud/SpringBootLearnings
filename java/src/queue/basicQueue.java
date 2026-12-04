package queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class basicQueue {
    public static void main(String[] args) {
        Queue<Integer> qu= new ArrayDeque<>();

        qu.add(1);
        qu.add(2);
        qu.add(3);
        qu.add(4);
        qu.add(5);
        System.out.println(qu);

         qu.remove();
         qu.poll();
        System.out.println(qu);
        System.out.println(qu.size());
        System.out.println(qu.size());
        System.out.println(qu);
        qu.poll();//
        System.out.println(qu);
        System.out.println(qu.element());

    }
}
