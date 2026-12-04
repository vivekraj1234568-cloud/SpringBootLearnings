package heaps;

import java.util.Collection;
import java.util.Collections;
import java.util.PriorityQueue;

public class kthSamllestEleFind {
    public static void main(String[] args) {
        int [] arr= {2,8,9,10,3,0,-4,70};
         int k=5;
         int n= arr.length;
        PriorityQueue<Integer>  pq= new PriorityQueue<>(Collections.reverseOrder());
        for (int ele:arr){
             pq.add(ele);
              if(pq.size()>k) pq.remove();

        }

        System.out.println(pq.peek());


    }
}
