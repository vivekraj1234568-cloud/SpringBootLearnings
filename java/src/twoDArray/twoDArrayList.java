package twoDArray;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class twoDArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> a= new ArrayList<>();
        a.add(0,45);
        a.add(1,55);
        a.add(2,90);
        a.add(3,89);
        ArrayList<Integer> b= new ArrayList<>();
        b.add(0,89);
        b.add(1,45);
        b.add(2,78);

        List<List<Integer>> arr= new ArrayList<>();
        arr.add(a);
        arr.add(b);
        for (int i = 0; i <arr.size() ; i++) {
            for (int j = 0; j < arr.get(i).size(); j++) {
                System.out.print(arr.get(i).get(j)+" ");
            }
            System.out.println();

        }

    }
}
