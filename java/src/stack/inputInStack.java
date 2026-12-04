package stack;

import java.util.Scanner;
import java.util.Stack;

public class inputInStack {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Stack<Integer>  st= new Stack<>();
        System.out.print("Enter the number of element you want to inseart: ");
         int n= sc.nextInt();
        System.out.println("Enter the element: ");
        for (int i = 0; i <n ; i++) {
             int x= sc.nextInt();
             st.push(x);

        }
        System.out.println(st);

    }
}
