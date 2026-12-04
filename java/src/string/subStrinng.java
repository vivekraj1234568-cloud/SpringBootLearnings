package string;

import java.util.Scanner;

public class subStrinng {
    public static void main (String [] args){
        String ss="viveksharma";
         int n= ss.length();
        for (int i = 0; i <= n; i++) {
            for (int j = i+1; j <= n; j++) {
                System.out.print(ss.substring(i,j)+" ");

            }
            System.out.println();

        }


    }
}
