package twoDArray;

public class waveForm {
    public static void main(String[] args) {
        int [][] arr={{3,4,5,6},{5,4,3,2},{6,6,5,3},{5,2,1,0}};
        int m= arr.length;
        int n= arr[0].length;
        for (int i = 0; i <m ; i++) {
            if (i%2==0){
                for (int j = 0; j < m; j++) {
                    System.out.print(arr[i][j]+" ");

                }
            }else {
                for (int j = n-1; j >=0; j--) {
                    System.out.print(arr[i][j]+" ");

                }
            }

        }
    }
}
