package hw1;

class Node {         //using double linked list to implement the Queue
    int data;
    Node next;

    public Node(int key) {
        data = key;
        next = null;
    }
}

public class AttackStrategyImplementation implements AttackStrategy {

    // Basic member of the class
    private Node head;
    private Node tail;
    

    // method
    public AttackStrategyImplementation(){
        head = null;
        tail = null;
    }

    @Override
    public void add(int newAttack){       //like enqueue, adding newone to the end
        if(newAttack <= 0){
            throw new IllegalStateException("Attack power needs to be positive!");
        }

        Node newNode = new Node(newAttack);

        if(isEmpty()){       //first case, head and tail are same node
            head = newNode;
            tail = newNode;
        }

        else{
            tail.next = newNode;  
            tail = newNode;             //updating the tail position
        }
    }

    @Override
    public int remove(){        //like dequeue
        if(isEmpty()){
            throw new IllegalStateException("Attack strategy is empty!");
        }

        int output = head.data;

        if(tail == head){       //last node standing (joke noted
            tail = null;
            head = null;
        }
        else{
            head = head.next;        //removing the first node
        }
        return output;
    }

    @Override
    public boolean isEmpty(){
        return head == null;
    }
    
}