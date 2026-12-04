package twoDArray;

public class sumTwoDArray {
    public static void main(String[] args) {
        int [][] arr= {{2,3,4},{5,6,7,},{9,8,3}};
        int n= arr.length;
        int m=arr.length;
        int sum=0;
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <m ; j++) {
               sum+= arr[i][j];

            }

        }
        System.out.println(sum);
    }
}
