package string;

import java.util.Arrays;

public class sortingString {
    public static void main(String[] args) {
        String sc="vivek sharma";
        char[] ch= sc.toCharArray();
        Arrays.sort(ch);
        for (char ele :ch){
            System.out.print(ele+" ");
        }

    }
}
