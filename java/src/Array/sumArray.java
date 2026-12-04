package Array;

import java.util.Scanner;

public class sumArray {
    public static void main(String[] args) {
        int[] arr= {3,4,5,5,3,4,20,4,4};
        int n= arr.length;
        int sum=0;
        for (int i = 0; i <n ; i++) {
            sum+= arr[i];

        }

        System.out.println(sum);
        }
    }

