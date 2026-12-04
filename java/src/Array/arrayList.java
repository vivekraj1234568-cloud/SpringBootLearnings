package Array;

import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Integer> arr= new ArrayList<>(5);
        arr.add(0,45);
        arr.add(1,56);
        arr.add(2,78);
        arr.add(3,90);
        arr.add(4,49);
        int n= arr.size();
        System.out.println(arr);
        for (int i = 0; i <n ; i++) {
            System.out.print(arr.get(i)+" ");


        }
        System.out.println();
        arr.set(3,788);
        for (int i = 0; i <n ; i++) {
            System.out.print(arr.get(i)+" ");


        }
        System.out.println();
        arr.remove(2);
        for (int i = 0; i <n-1 ; i++) {
            System.out.print(arr.get(i)+" ");


        }



        }





    }

