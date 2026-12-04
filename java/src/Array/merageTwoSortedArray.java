package Array;

public class merageTwoSortedArray {
    public static void main(String[] args) {
        int [] a={12,23,45,67,78,89,90};
        int [] b={11,25,36,49,57,69,79,100,289,465};
        int [] c= new int[a.length+b.length];
        int i=0,j=0,k=0;
        while(i<a.length && j<b.length){
            if (a[i]>b[j]) {
                c[k]=b[j];
                j++;k++;

            }else {
                c[k]=a[i];
                i++;k++;
            }

        }
        if (j==b.length) {
            while (i < a.length) {
                c[k] = a[i];
                i++;
                k++;
            }
        }
        if (i==a.length) {
            while (j < b.length) {
                c[k] = b[j];
                j++;
                k++;
            }
        }
       for (int ele:c){
           System.out.print(ele+" ");
       }
    }
}
