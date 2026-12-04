package Array;

import java.lang.reflect.Array;
import java.util.Arrays;

public class copyArray {
    public static void  print (int[] arr){
        for (int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        int [] arr= {3,4,56,7,8,2,3,5};
        print(arr);
//    ---------->  shallow copy  <-----------
        int []  nums= arr;
        nums[0]=78;
        System.out.println(nums[0]);
        print(arr);
//        ----------> deep copy <-----------
        int [] num2= Arrays.copyOf(arr,arr.length);
        num2[0]=70;
        System.out.println(num2[0]);
        print(arr);

    }
}
