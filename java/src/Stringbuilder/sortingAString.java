package Stringbuilder;

import java.util.Arrays;

public class sortingAString {
    public static void main(String[] args) {
        StringBuilder str= new StringBuilder("vivek");
        char[] ch = str.toString().toCharArray();
        Arrays.sort(ch);
        for (char ele:ch){
            System.out.print(ele+" ");
        }

    }
}
