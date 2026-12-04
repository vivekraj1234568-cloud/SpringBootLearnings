package binaryTree;

public class searching {
    public static void main(String[] args) {
        int [] arr= {1,2,4,6,10,12};
         int n= arr.length;
          int target= 9;
          int i=0,j=n-1;
           while(i <= j){
               if(arr[i]+arr[j] == target){
                   System.out.println("Elements are present");
                   return;
               }else if(arr[i]+arr[j] > target){
                   j--;
               }else i++;

           }
        System.out.println("Elememts are not present");
    }
}
