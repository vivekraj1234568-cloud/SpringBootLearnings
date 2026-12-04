package Array;

import java.lang.reflect.Method;

public class zerosAndOnes {
    public static void main(String[] args) {
        int [] arr={0,1,0,1,0,1,1,0,1,1,0,0,};
        int n= arr.length;
        int noOfzeroes=0;
        for (int i = 0; i <n ; i++) {
            if (arr[i]==0) noOfzeroes++;
        }
        for (int i = 0; i < n; i++) {
            if (i<noOfzeroes) arr[i]=0;
            else arr[i]=1;

        }
        for (int ele:arr){
            System.out.print(ele+" ");
        }
        System.out.println();
//  ---------------->  METHOD 2 <-----------------
        int i=0,j=n-1;
        while(i<=j){
            if (arr[i]==0) i++;
            if (arr[j]==1)j--;
            if (i>= j) break;
            if (arr[i]==1 && arr[j]==0){
                arr[i]=0;
                arr[j]=1;
                i++;j--;
            }
        }
        for (int ele: arr){
            System.out.print(ele+" ");

        }
        System.out.println();

    }
}
