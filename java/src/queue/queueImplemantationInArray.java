package queue;


public class queueImplemantationInArray {
    public static class queueA {
        int f = -1;
        int r = -1;
        int size = 0;
        int[] arr = new int[5];

        public void add(int val) {
            if (r == arr.length - 1) {
                System.out.println("Queue is full");
                return;

            }
            if (r == -1) {
                r = f = 0;
                arr[0] = val;
            } else {
                arr[++r] = val;
            }
            size++;

        }

        public int remove() {
            if (size == 0) {
                System.out.println("queue is empty!");
            }
            f++;
            size--;
            return arr[f - 1];
        }

        public int peek() {
            if (size == 0) {
                System.out.println("queue is empty!");
                return -1;
            }
            return arr[f];
        }

        public boolean isEmpty() {
            if (size == 0) return true;
            else return false;
        }

        public void display() {
            if (size == 0) {
                System.out.println("Queue is empty !");
                return;
            } else {
                for (int i = f; i <= r; i++) {
                    System.out.print(arr[i] + " ");

                }
                System.out.println();
            }

        }
        public int size(){
            return  size;
        }
    }

        public static void main(String[] args) {
            queueA st = new queueA();
             st.add(1);
             st.add(2);
             st.add(3);
             st.add(4);
             st.add(5);
               st.display();
            System.out.println(st.size());
            st.remove();
             st.display();
            System.out.println(st.peek());
            System.out.println(st.isEmpty());

        }
    }
