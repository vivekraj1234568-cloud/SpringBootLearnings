package dynamicProgramming;

public class subSet {
     public  static  boolean subSet( int i, int [] arr, int target, int [][] dp ){
          if(i== arr.length){
               if(target==0) return true;
                else  return false ;
          }
           if (dp[i][target]!=-1) return (dp[i][target]==1);
           boolean ans=false;
          boolean skip = subSet(i+1 ,arr, target,dp);
          if(target-arr[i]<0) ans = skip;
          else {
              boolean pick=  subSet(i+1,arr, target-arr[i],dp );
                ans =skip||pick;
          }
         dp[i][target] = ans ? 1 : 0;
         return ans;

     }
    public static void main(String[] args) {
        int[] arr={8,6,2,4};
        int target =10;
         int n= arr.length;
          int [][] dp = new int [n][target+1];
           for(int i=0; i<dp.length; i++)
               for(int j=0;j<dp[0].length;j++)
                    dp[i][j]=-1;
           System.out.println(subSet(0, arr, target ,dp));



    }
}
