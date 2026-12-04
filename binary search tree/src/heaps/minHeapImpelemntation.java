package heaps;

import static java.util.Collections.swap;

class  MinHeap {
    int[] arr;
    int size;

    MinHeap(int capacity) {
        arr = new int[capacity];
        size = 0;
    }

    public void add(int num) throws Exception {
        if (size == arr.length) throw new Exception("Heap is full");
        arr[size++] = num;
        upHeapify(size - 1);
    }

    public void upHeapify(int indx) {
        if (indx == 0) return;
        int parents = (indx - 1) / 2;
        if (arr[indx] < arr[parents]) {
            swap(indx, parents);
            upHeapify(parents);
        }
    }

    public void swap(int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }

    public int size() {
        return size;
    }

    public int peek() throws Exception {
        if (size == 0) throw new Exception("Heap is Empty");
        return arr[0];
    }

    public int remove() throws Exception {
        if (size == 0) throw new Exception("Heap is Empty");
        int peek = arr[0];
        swap(0, size - 1);
        size--;
        downHeapify(0);
        return peek();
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
}

public class minHeapImpelemntation {
    public static void main(String[] args) throws Exception {
        MinHeap pq = new MinHeap(10);
        pq.add(20);
        pq.add(2);
         pq.add(45);
        System.out.println(pq.peek());
          pq.remove();
        System.out.println(pq. peek());
    }
}
