public class example_dsa{
public static void main(String[] args) {
    int n=6;
     LinkedList ll = new LinkedList();
    for(int i=1;i<n;i++){
        // ll.insertAtEnd(i*8);
        if(i>=5){
            ll.insertAtEnd(i*10);
        }
        else{
            ll.insertAtEnd(i*20);
        }
    }
    ll.printList();
    }
}
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}


class LinkedList {
    Node head;


    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

 
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }  
}
