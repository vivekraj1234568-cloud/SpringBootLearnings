package twoDArray;

public class addOfTwoMatrix {
    public static void main(String[] args) {
        int [][] a= {{4,5,3,3},{5,3,2,2},{4,3,2,2},{5,5,3,2}};
        int [][] b= {{3,2,4,5},{4,3,3,4},{4,2,2,4,},{4,4,2,5}};
        int n= a.length;
        int m= b[0].length;
        int [][] sum= new int[n][m];
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <m ; j++) {
                sum[i][j]=a[i][j]+ b[i][j];

            }
        }

     for (int [] ele:sum){
         for (int x: ele){
             System.out.print(x+" ");
         }
         System.out.println();
     }
        }

}
