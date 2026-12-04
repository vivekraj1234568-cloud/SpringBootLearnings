package stack;

import java.util.Stack;

public class prefixEvaluttion {
    public static void main(String[] args) {
        String perfix="-9/*+5346";
        Stack<Integer> val= new Stack<>();
        for (int i = perfix.length()-1; i>=0 ; i--) {
            char ch= perfix.charAt(i);
            int ascii=(int) ch;
            if (ascii>=48 && ascii<=57){
                val.push(ascii-48);
            }
            else{
                int v1= val.pop();
                int v2= val.pop();
                if (ch=='-') val.push(v1-v2);
                if (ch=='+') val.push(v1+v2);
                if (ch=='*') val.push(v1*v2);
                if (ch=='/') val.push(v1/v2);
            }

        }
        System.out.println(val.peek());
    }
}
