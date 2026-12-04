package heaps;

 class MaxHeap {
     int[] arr;
     int size;
     MaxHeap(int capacity) {
         arr = new int[capacity];
         size = 0;
     }

     public void add(int num) {
         arr[size++] = num;
         downHeapify(size - 1);

     }

     public void downHeapify(int i) {
         int lc = 2 * i + 1, rc = 2 * i + 2;
         int minIndx = i;
         if (lc < size && arr[lc] < arr[minIndx]) minIndx = lc;
         if (rc < size && arr[rc] < arr[minIndx]) minIndx = rc;
         if (minIndx == i) return;
         swap(i, minIndx);
         downHeapify(minIndx);
     }

     public void swap(int i, int j) {
         int temp = arr[i];
         arr[i] = arr[j];
         arr[j] = temp;
     }
      public int peek(){
          return arr[0];
      }

 }
public class maxHeapImplementataion {
    public static void main(String[] args) {
        MaxHeap pq = new MaxHeap(10);
        pq.add(49);
         pq.add(34);
          pq.add(20);
           pq.add(2);;
            pq.add(0);
             pq.add(89);

        System.out.println(pq.peek());


    }
}
