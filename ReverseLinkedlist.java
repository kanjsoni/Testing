class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}



public class ReverseLinkedlist {
    Node head;
    void insert(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
    }

    void reverse(){
        Node prev = null;
        Node curr = head;

        while(curr != null){
            Node next = curr.next;
            prev = curr;
            curr = next;
        
        }
        head = prev;
    }

    void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null");
    }

    

    public static void main(String[] args) {
        ReverseLinkedlist list = new ReverseLinkedlist();
        list.insert(29);
        list.insert(87);
        list.insert(56);
        list.display();
    
    }
    


}
