package stack;


import java.util.Stack;

public class nextGreatestElement {
    public static void main(String[] args) {
//        int[] arr={1,3,2,1,8,6,3,4};
//        int[] res= new  int[arr.length];
//        for (int i = 0; i <arr.length ; i++) {
//             res[i]=-1;
//            for (int j = i+1; j <arr.length ; j++) {
//                if ( arr[j]> arr[i]){
//                    res[i]=arr[j];
//                    break;
//                }
//
//            }
//
//        }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i]+" ");
//
//        }
//        System.out.println();
//        for (int i = 0; i <res.length ; i++) {
//            System.out.print( res[i]+" ");
//
//        }
         int [] arr= {100,80,60,70,60,75,85};
          int n= arr.length;
          int [] res= new int[arr.length];
           int m= res.length;
         Stack<Integer> st= new Stack<>();
         res[0]= -1;
         st.push(arr[0]);
        for (int i = 1; i <n ; i++) {
             while( st.size()>0 &&st.peek()< arr[i]){
                 st.pop();
             }
              if (st.size()==0) res[i]=-1;
              else res[i]=st.peek();
              st.push(arr[i]);

        }

        for (int  i = 0;  i <m ;  i++) {
            System.out.print(res[i]+" ");

        }
        System.out.println();


    }
}
