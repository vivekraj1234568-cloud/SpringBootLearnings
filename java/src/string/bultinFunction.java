package string;

import java.sql.SQLOutput;

public class bultinFunction {
    public static void main(String[] args) {
        String str = "vivek sharma";
        System.out.println(str.length());
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());
        System.out.println(str.contains("ama"));
        System.out.println(str.startsWith("viv"));
        System.out.println(str.endsWith("ma"));
        System.out.println(str.charAt(2));
        System.out.println(str.indexOf('r'));
        System.out.println(str.concat("vcjjdd"));
        System.out.println(str.substring(2));
    }
}
