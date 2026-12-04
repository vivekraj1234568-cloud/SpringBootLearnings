package twoDArray;

public class scoreAfterFlipingMatrix {
    public static void main(String[] args) {
        int [][] arr={{1,0,1,0},{0,1,0,1},{0,1,0,0}};
        int m= arr.length;
        int n= arr[0].length;
        for (int i = 0; i < m; i++) {
            if (arr[i][0]==0){
                for (int j = 0; j < n; j++) {
                    if (arr[i][j]==0) arr[i][j]=1;
                    else {
                        arr[i][j]=0;
                    }

                }
            }
            for (int j = 1; j < n; j++) {
                int noOfZeros=0;
                int noOfOnes=0;
                for (int k = 0; k <m ; k++) {
                    if (arr[i][j]==0)noOfOnes++;
                    else {
                        noOfOnes++;
                    }

                }
                if (noOfZeros> noOfOnes){
                    for (int k = 0; k <m ; k++) {
                        if (arr[i][j]==0) arr[i][j]=1;
                        else arr[i][j]=0;

                    }
                }

            }

        }
        for (int i = 0; i <m ; i++) {
            for (int j = 0; j <n ; j++) {
                System.out.print(arr[i][j]+" ");

            }
            System.out.println();

        }
    }
}
