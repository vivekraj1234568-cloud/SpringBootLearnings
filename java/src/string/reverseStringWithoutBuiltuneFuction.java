package string;

public class reverseStringWithoutBuiltuneFuction {
    public static void main(String[] args) {
        String str ="vivek sharma";
        int n= str.length();
        String sc="";
        for (int i = n-1; i >=0 ; i--) {
            sc+=str.charAt(i);




        }
        System.out.println(sc);

    }
}


