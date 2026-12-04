package Stringbuilder;

public class bultanFunction {
    public static void main(String[] args) {
        StringBuilder str= new StringBuilder("hello");
        str.setCharAt(0,'y');
        System.out.println(str);
         StringBuilder sc= new StringBuilder("vivek sharma");
         sc.append("8uejnd");
        System.out.println(sc);
        StringBuilder sg=new StringBuilder("vivek sharma");
        sg.insert(3,"bvjdsksd");
        System.out.println(sg);
        StringBuilder sx=new StringBuilder("vivek sharma");
        sx.deleteCharAt(2);
        System.out.println(sx);
        StringBuilder su= new StringBuilder("vivek sharma");
        su.reverse();
        System.out.println(su);

    }
}
