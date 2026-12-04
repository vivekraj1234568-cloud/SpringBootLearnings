package singlyLinklist;
class  node{
    int val;
    node next;
    node(int val){
        this.val= val;
    }

}

public class printLinklist {
    public static  void  print (node head){
        node temp= head;
        while (temp!= null){
            System.out.println(temp.val);
            temp= temp.next;
        }
    }
    public static void main(String[] args) {

        node a= new node(30);
        node b= new node(69);
        node c= new node(30);
        node d= new node(320);
        node e= new node(90);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        print(a);

    }
}
