package dynamicProgramming;

public class unboundedKnapsack {
    public static int profit(int i, int [] val, int [] wet, int c, int [][] dp){
         if( i<0) return 0;
         if(dp[i][c]!=-1) return dp[i][c];
         int skip= profit(i-1, val,wet,c,dp);
          if(wet[i]>c) return dp[i][c]= skip;
          int pick= val[i]+profit(i,val,wet, c-wet[i],dp);
           return dp[i][c]=Math.max(pick,skip);
     }
    public static void main(String[] args) {
        int[] val={6,3,9,25};
         int[] wet={2,2,8,9};
          int c=9;
          int n= wet.length;
          //  0 to  n-1  | c=c to 0
         int [][] dp= new int[n][c+1];
        for (int i = 0; i <dp.length ; i++) {
            for (int j = 0; j <dp[0].length ; j++) {
                dp[i][j]=-1;

            }

        }
        System.out.println(profit(n-1,val,wet,c ,dp));

    }
}
