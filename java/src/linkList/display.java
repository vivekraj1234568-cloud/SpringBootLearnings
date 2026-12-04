package linkList;

public class display {
    public static void  print(node head){
         node temp= head;
         while (temp!= null){
             System.out.println(temp.val);
             temp= temp.next;
         }
    }
    public static void displayRecurvilay(node head){
        if (head== null) return;
        System.out.println(head.val);
        displayRecurvilay(head.next);
    }

    public static void main(String[] args) {
        node a= new node(100);
        node b= new node(200);
        node c= new node(300);
        node d= new node(400);
        node e = new node(500);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        displayRecurvilay(a);
        print(a);

    }

}
