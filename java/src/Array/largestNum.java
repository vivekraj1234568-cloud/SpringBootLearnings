package Array;

public class largestNum {
    public static void main(String[] args) {
        int [] arr= {2,4,5,3,5,7,8,78,4,};
        int n= arr.length;
        int mx= Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
           if (arr[i]>mx) mx= arr[i];
        }
        int smx= Integer.MIN_VALUE;
        for (int i = 0; i <n ; i++) {
            if (arr[i]!= mx && smx<arr[i]){
                smx= arr[i];

        }


        }
        System.out.println(smx);
        System.out.println(mx);
        }
}
