package twoDArray;

public class maxNumFind {
    public static void main(String[] args) {
        int[][] arr = {{3, 4, 3}, {78, 7, 8}, {90, 8, 9}};
        int m = arr.length;
        int n = arr.length;
        int mx= Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j <n ; j++) {
                if (arr[i][j]> mx){
                    mx= arr[i][j];


                }


            }

        }
        System.out.println(mx);
    }
}
