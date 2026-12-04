package singlyLinklist;

import java.sql.SQLOutput;

class  sll {
    node head;
    node tail;
    int size;

    void insertAtHead(int val) {
        node temp = new node(val);
        if (head == null) head = tail = temp;
        else {
            temp.next = head;
            head = temp;
        }
        size++;
    }
    void  print(){
        node temp= head;
        while(temp!=null){
            System.out.println(temp.val);
            temp= temp.next;
        }
    }

}

public class implemetionLinklist {

    public static void main(String[] args) {
        sll list= new sll();
        list.insertAtHead(23);
        list.print();

    }
}
