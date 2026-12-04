package dynamicProgramming;

public class mcmMemoization {
    public static  int MCM(int i, int j, int [] arr,int [][] dp ){
        if(i==j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int minCost=Integer.MAX_VALUE;
        for(int k=i;k<j;k++){
            int  x= arr[i]*arr[k+1]* arr[j+1];
            int totalCost= MCM(i,k,arr,dp)+ MCM(k+1,j,arr,dp)+x;
            minCost = Math.min(minCost,totalCost);


        }
        return dp[i][j]= minCost;

    }

    public static void main(String[] args) {
        int [] arr={1,2,3,4,2};
        int n= arr.length;
        int [][] dp = new int[n-1][n-1];
        for (int i = 0; i <n-1 ; i++)
            for (int j = 0; j <n-1 ; j++)
                dp[i][j]=-1;
        System.out.println(MCM(0,n-2,arr ,dp));

    }
    }


