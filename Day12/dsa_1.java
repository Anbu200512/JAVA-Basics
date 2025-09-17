public class dsa_1{
    public static void main(String[] args){
         LL list = new LL();
         int n=30;
         for(int i=1;i<=n;i++){
            if(i%2==0){
                list.insertFirst(i);
            }
         }
         list.display();
        //  list.insertFirst(3);
        //  list.insertFirst(2);
        //  list.insertFirst(8);
        
    }
}
// this is for linkedlist implementation

 class LL{
    Node head;
    Node tail;
    int size;
    public LL(){
        this.size = 0;
    }
    ///this  is for creata a first element in the linked list
    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;
        if(tail == null){
            tail = head;
        }
        // size++;
    }

    //this is for display the linked list using temp
    public void display(){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.value +" --> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    //this is for node template
    class Node {
         int value;   // assign the value to node
         Node next; //pointing to the next node
         public Node(int value) {
            this.value = value;
        }
        public Node(int value,Node next){
            this.value = value;
            this.next = next;
}
}

}