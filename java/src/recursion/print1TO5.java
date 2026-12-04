package recursion;

public class print1TO5 {
     public static  int  power(int n){
         if( n==0 || n==1) return n;
         return n*n;



     }

    public static void main(String[] args) {
        System.out.println(power(10));

    }
}
