package stack;

import java.util.Stack;

public class perfixToInfix {
    public static void main(String[] args) {
        String perfix="-9/*+5346";
        Stack<String> val= new Stack<>();
        for (int i = perfix.length()-1; i >=0; i--) {
            char ch= perfix.charAt(i);
            int ascii=(int) ch;
            if (ascii>=48 && ascii<=57){
                String s= "" + ch;
                 val.push(s);

            }
            else{
                String v1=val.pop();
                String v2= val.pop();
                char o= ch;
                String t= "("+v1+o+v2+")";
                val.push(t);
            }

        }
        System.out.println(val.peek());
    }
}
