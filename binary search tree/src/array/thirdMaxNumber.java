package array;
 class node   {
      node head;
       node tail;
        int size;
           node next;
       int value;
        node( int value){
             this .value= value;
        }

 }

public class thirdMaxNumber {
      public  static  void main ( String[] arg){
           node a= new node( 38);
            node b= new node( 34);
             node c= new node (48);
              node d= new node(78);
               node e= new node( 12);


                a.next = b;
                 b.next =c;
                  c.next= d;
                   d.next=e;
                      print(a);


      }
//       public  static  void  display( node head){
//           node  temp= head;
//            while(temp!= null){
//                System.out.println( temp.value);
//                 temp= temp.next;
//            }
//       }
     public static void insert (node head){

     }
        public static  void  print( node head){
           if( head== null) return;
           System.out.println(head.value);
            print(head.next);
        }
         }