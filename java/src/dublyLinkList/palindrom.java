package dublyLinkList;
class Node {
    int val;
    Node next;
    Node previ;
    Node(int val) {
        this.val = val;
    }
}
public class palindrom {
    public static boolean isPalindrom(Node head){
        Node h= head;
        Node t=head;
        while(t.next!=null){
            t=t.next;
        }
        while(h != t && t != h.previ){
            if (h.val!=t.val)
                return false;
            h=h.next;
            t=t.previ;
        }
        return true;
    }
    public static void main(String[] args){
        Node a=new Node(23);
        Node b= new Node (22);
        Node c= new Node (40);
        Node d= new Node(40);
        Node e= new Node(22);
        Node f= new Node(23);
        a.next=b;
        a.previ=null;
        b.next= c;
        b.previ=a;
        c.next= d;
        c.previ=b;
        d.next=e;
        d.previ=c;
        e.next= f;
        e.previ=d;
        f.next=null;
        f.previ=e;
        System.out.println(isPalindrom(a));
    }
}