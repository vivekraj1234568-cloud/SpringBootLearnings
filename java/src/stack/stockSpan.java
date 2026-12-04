package stack;

import java.util.Stack;
public class stockSpan {

        public static void main(String[] args) {
            int[] arr = {100, 80, 60, 70, 60, 75, 85};
            int n = arr.length;
            int[] res= new int[n];
            Stack<Integer> st = new Stack<>();
            // first day span is always 1
            res[0] = 1;
            st.push(0);
            for (int i = 1; i < n; i++) {
                // remove smaller or equal elements
                while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                    st.pop();
                }
                // if stack becomes empty
                if (st.isEmpty()) {
                    res[i] = i + 1;
                }
                else {
                    res[i] = i - st.peek();
                }
                // push current index
                st.push(i);
            }
            // print answer
            for (int i = 0; i < n; i++) {
                System.out.print(res[i] + " ");
            }
        }
    }

