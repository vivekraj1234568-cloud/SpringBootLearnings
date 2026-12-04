package twoDArray;

public class sprialMatrix {
    public static void main(String[] args) {
        int [][] arr= {{1,2,3,4,},{5,6,7,8},{9,10,11,12},{13,14,15,16},{17,18,19,20}};
        int  m= arr.length;
        int n= arr[0].length;
        int minr= 0, maxr= m-1;
        int minc=0, maxc=n-1;
        while(minr<=maxr && minc<= maxc){
            for (int j = minc; j <= maxc; j++) {
                System.out.print(arr[minr][j]+" ");



            }
            minr++;
            for (int i = minr; i <=maxr ; i++) {
                System.out.print(arr[i][maxc]+" ");


            }
            maxc--;
            for (int j = maxc; j >= minc; j--) {
                System.out.print(arr[maxr][j]+" ");


            }
            maxr--;
            for (int i =maxr; i>=minr ; i--) {
                System.out.print(arr[i][minc]+" ");


            }
            minc++;

        }
    }
}
