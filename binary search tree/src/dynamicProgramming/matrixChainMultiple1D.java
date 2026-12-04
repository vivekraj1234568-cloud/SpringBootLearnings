package dynamicProgramming;

public class matrixChainMultiple1D {
        public static  int MCM(int i, int j, int [] arr){
            if(i==j) return 0;
            int minCost=Integer.MAX_VALUE;
            for(int k=i;k<j;k++){
                int  x= arr[i]*arr[k+1]* arr[j+1];
                int totalCost= MCM(i,k,arr)+ MCM(k+1,j,arr)+x;
                minCost = Math.min(minCost,totalCost);


            }
            return minCost;

        }

        public static void main(String[] args) {
            int [] arr={1,2,3,4,2};
            int n= arr.length;
            System.out.println(MCM(0,n-2,arr));

        }
    }




