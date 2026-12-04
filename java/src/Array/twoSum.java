package Array;

public class twoSum {
    public static void main(String[] args) {
        int[] arr= {3,4,5,3,2,4,3,2,9,4,3,5,};
        int n= arr.length;
        int target= 10;
        for (int i = 0; i <n ; i++) {
            for (int j = i+1; j < n; j++) {
                if (arr[i]+arr[j]== target){
                    System.out.println(i+" "+j);
                }

            }

        }


    }
}
