package Array;

import java.util.Arrays;

public class arrayReversa {
    public static void main(String[] args) {
        int [] arr= {34,23,12,33,48,99,67,45,78};
        int n= arr.length;
        int i=0,j=n-1;
        while(i<=j){
            int temp = arr[i];
            arr[i]= arr[j];
            arr[j]= temp;

            i++;j--;
        }
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        }

        }




