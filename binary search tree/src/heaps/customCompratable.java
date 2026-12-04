package heaps;

import java.util.Arrays;
import java.util.PriorityQueue;

public class customCompratable {
    public  static class student implements Comparable<student>{
         String name;
           int  rolln;
           double marks;
            student(String name ,int  rolln, double marks){
                 this. name = name;
                  this.rolln= rolln;
                   this.marks=marks;
            }
             public int compareTo(student s){
//                 return this.rolln-s.rolln;
//                 return (int) (this.marks-s.marks);
                 return this.name.charAt(0  )-s.name.charAt(0);
             }
    }
      public static  void print(student[] arr){
          for (int i = 0; i <arr.length ; i++) {
              System.out.print(arr[i].name+" ");
              System.out.print(arr[i].rolln+" ");
              System.out.println(arr[i].marks+" ");

          }
          System.out.println();
      }

     public static void main(String[] args){
        student [] s= new student[4];
        s[0]= new student("raghav",10,89);
         s[1]= new student("sachin",4,49);
         s[2]= new student("vivek",9,90);
         s[3]= new student("rohan",15,68);
          print(s);
         Arrays.sort(s);
         print(s);
     }
}
