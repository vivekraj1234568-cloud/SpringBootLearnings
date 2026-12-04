package Array;

public class zeroesOnesTwo {
    public static void main(String[] args) {
        int [] arr= {2,1,0,2,1,0,1,2,0,2,1,0,1,1,2};
        int n= arr.length;
        int low=0,mid=0,high=n-1;
        while(mid<=high){
            if (arr[mid]==0) {
                int temp = arr[mid];
                arr[mid] = arr[low];
                arr[low] = temp;
                low++; mid++;
            }
                else if (arr[mid]==1) mid++;
                else {
                    int temp= arr[mid];
                    arr[mid]= arr[high];
                    arr[high]= temp;
                    high--;
            }
        }
//        -----------> METHOD <---------------

        int noOFZeroes=0;
        int noOfOnce=0;
        for (int i = 0; i <n ; i++) {
            if (arr[i]==0) noOFZeroes++;
            if (arr[i]==1) noOfOnce++;

        }
        for (int i = 0; i <n ; i++) {
            if (i<noOFZeroes) arr[i]=0;
            else if (i<noOFZeroes+noOfOnce) arr[i]=1;
            else {
                arr[i]=2;
            }

            }
        for (int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
