package twoDArray;

public class sumOfTwoArray {
    public static void main(String[] args) {
        int [][] arr= {{4,3,5,4},{9,3,4,5},{4,8,4,3}};
        int n= arr.length;// row
        int m= arr[0].length;// cloum
      int sum= 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sum+= arr[i][j];


            }

        }
        System.out.println(sum);

    }
}
