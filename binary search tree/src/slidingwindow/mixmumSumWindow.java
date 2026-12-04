package slidingwindow;

public class mixmumSumWindow {
    public static void main(String[] args) {
        int [] arr = {10,20, 1,3 ,-40, 90, 10};
         int n= arr.length;
          int k= 3;
           int maxSum= 0;

//          for(int i=0 ;i<n-k+1;i++){
//               int sum=0;
//              for (int j = i; j <=i+k-1; j++) {
//                  sum+=arr[j];
//
//              }
//               maxSum=Math.max(maxSum, sum);
//
//          }
//        System.out.println(maxSum);
         int i=0, j=k-1, sum=0;
        for (int l = 0; l <= k-1; l++) {
             sum+=arr[l];

        }
         i++; j++;
         while(j<n){
             sum = sum- arr[i-1]+ arr[j];
              maxSum= Math.max(maxSum, sum);
              i++;j++;

         }
        System.out.println(maxSum);


        }
    }

