package twoDArray;

public class transposeMatrix {
    public static void main(String[] args) {
//        int [][]arr= {{3,4,5,},{4,3,2},{5,4,3}};
//            int m= arr.length;
//        for (int i = 0; i < m; i++) {
//            for (int j = 0; j <i ; j++) {
//                int temp= arr[i][j];
//                arr[i][j]= arr[j][i];
//                arr[j][i]= temp;
//            }
//        }
//        for (int i = 0; i <m ; i++) {
//            for (int j = 0; j <m ; j++) {
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//        -----------> 2 method  <------------
        int [][] arr= {{3,5,2,4},{4,3,7,5},{7,8,9,4}};
        int m= arr.length;
        int n=arr[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j]+" ");

            }
            System.out.println();

        }
        int [][] transspose= new int[n][m];
        for (int j = 0; j <n ; j++) {
            for (int i = 0; i < m; i++) {
                transspose[j][i]=arr[i][j];
                System.out.print(transspose[j][i]+" ");
            }
            System.out.println();
        }


    }
}