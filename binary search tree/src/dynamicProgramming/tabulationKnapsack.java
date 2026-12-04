package dynamicProgramming;

public class tabulationKnapsack {
    public static void main(String[] args) {
        int[] val={5,3,7,16};
        int[] wet={1,2,8,10};
        int c=8;
        int n= wet.length;
        //  i= n-1 to 0   | c=c to 0
        int [][] dp= new int[n][c+1];
        for (int i = 0; i <dp.length ; i++) {
            for (int j = 0; j <dp[0].length ; j++) {
                int skip = (i>0) ? dp[i-1][j]:0;
                if ( wet[i]>j) dp[i][j]= skip;
                else {
                    int pick= val[i];
                     pick += ((i>0) ? dp[i-1][j-wet[i]] :0);
                      dp[i][j]=Math.max(pick,skip);
                }

            }

        }
        System.out.println(dp[n-1][c]);
    }
}
