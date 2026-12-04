package heaps;

import java.util.PriorityQueue;

public class kthLargestEleFind {
    public static void main(String[] args) {
        int [] arr= {2,8,9,10,3,0,-4,70};
        int k=3;
        int n= arr.length;
        PriorityQueue<Integer> pq= new PriorityQueue<>();
         for (int ele:arr){
              pq.add(ele);
              if (pq.size()>k) pq.remove();

         }
        System.out.println(pq.peek());

    }
}
