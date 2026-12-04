package linkList;

import javax.print.attribute.standard.Fidelity;

class  sll {
    node head;
    node tail;
    int size;

    void insertAtTail(int val) {
        node temp = new node(val);
        if (head == null) head = tail = temp;
        else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    void insertAtHead(int val) {
        node temp = new node(val);
        if (head == null) head = tail = temp;
        else {
            temp.next = head;
            head = temp;
        }
        size++;
    }

    void insert(int idx, int val) {

        if (idx == 0) {
            insertAtHead(val);
            return;
        }
        if (idx == size) {
            insertAtTail(val);
            return;
        }
        if (idx > size) {
            System.out.println("invalid indx");
        }
        node temp = new node(val);
        node x = head;
        for (int i = 1; i < idx - 1; i++) {
            x = x.next;

        }
        temp.next = x.next;
        x.next = temp;
        size++;
    }
    int get(int idx) throws Error {
        if (idx == size - 1) return tail.val;
        if (idx > size || idx < 0) {
            throw new Error("inviald code");
        }
        node temp= head;
        for (int i = 0; i < idx; i++) {
            temp=temp.next;
            
        }
        return temp.val;
    }
     void set (int idx,int val) throws Error {
        if (idx == size - 1) {
            tail.val= val;
        }
        if (idx > size || idx < 0) {
            throw new Error("inviald code");
        }
        node temp= head;
        for (int i = 0; i < idx; i++) {
            temp=temp.next;

        }
        temp.val=val;
    }
    void  deleteAtHead() throws Error{
        if (head==null) throw new Error("linkList is empty");
        head= head.next;
        size--;
    }
    void delete(int indx)  throws Error{
        if (indx==0){
            deleteAtHead();
            return;
        }
        if (indx<0|| indx>=size) throw new Error("invalid indx");
        node temp= head;
        for (int i = 1; i <=indx-1 ; i++) {
            temp= temp.next;
        }
        if (temp.next== tail) tail=temp;
        temp.next= temp.next.next;
        size--;
    }
    void display() {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    void size() {
        System.out.println(size);
    }
}



public class insetEndOfLinkList {
    public static void main(String[] args) {
        sll list= new sll();
        list.insertAtTail(40);
        list.insertAtTail(58);
        list.display();
        list.insertAtTail(90);
        list.display();
        list.insertAtHead(10);
        list.display();
        list.size();
        list.insertAtTail(34);
        list.display();
        list.insertAtHead(40);
        list.display();
list.insert(2,78);
list.display();
list.insert(0,90);
list.display();
       list.set(4,999);
       list.display();
       list.deleteAtHead();
       list.display();
       list.size();
       list.delete(2);
       list.display();
       list.size();

    }
}
