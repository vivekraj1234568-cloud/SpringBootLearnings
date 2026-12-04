package linkList;
class node2 {
    int val ;
     node2 next;
     node2(int val){
         this.val=val;
     }

}

public class pratices {
    public   static  void  print(node2 head){
        node2  temp= head;
        while(temp!=null){
            System.out.println(temp.val);
            temp= temp.next;

        }
    }
    public static void main(String[] args) {
        node2 a= new node2(10);
        node2 b= new node2(20);
        node2 c= new node2(30);
        node2 d= new node2(40);
        node2 e= new node2(50);
        node2 f= new node2(60);
        node2 g= new node2(70);
        node2 h= new node2(80);
        node2 i= new node2(90);
        node2 j= new node2(100);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        f.next=g;
        g.next=h;
        h.next=i;
        i.next=j;
       print(a);






    }
}
