package MyLinkedList;

public class CircularLinkedList {
    private Node head, tail;

    public CircularLinkedList() {
        head = tail = null;
    }
    
    public void addNodeAtHead(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            newNode.setNext(head);
        }
        else{
            newNode.setNext(head);
            head = newNode;
            tail.setNext(head); //last node is pointing to first node
        }
        System.out.println("Inserted element successfully!");
    }

    public void display(){
        if(head == null){
            System.out.println("Empty list");
            return;
        }
        Node t = head;
        do{
            System.out.print("==>"+t.getData());
            t = t.getNext();
        }while(t != head);
        System.out.println();
    }

    //write code for the following methods
    public void insertAtTail(int data){

    }

    public void insertAtPosition(int data, int pos){
        // Create a new node
        //if position is 1, insert at beginning
        //Otherwise, traverse to the node at position - 1
        //Connect the new node to the next node
        //Connect the previous node to the new node.
        //if inserted at the last position, update tail.
    }
}
