package hw1;

class Node {         //using double linked list to implement the stack
    int data;
    Node next;

    Node(int key){
        data = key;
        next = null;
    }
}

public class ShieldImplement implements Shield{
    private Node top;
    private int sumPower;
    private int number;

    public ShieldImplement() {
        top = null;
        sumPower = 0;
        number = 0;
    }
    
    @Override
    public void AddShield(int newShield){       //like push, adding newone to the top
        if(newShield <= 0){
            throw new IllegalStateException("Shield power needs to be positive!");
        }

        Node newNode = new Node(newShield);
        newNode.next = top;
        top = newNode;
        number++;
        sumPower += newShield;
    }

    @Override
    public int RemoveShield(){              //like pop, removing the top one 
        if(isEmpty()){
            throw new IllegalStateException("Shield is empty!");
        }

        int key = top.data;
        top = top.next;
        number--;
        sumPower -= key;
        return key;
    }

    @Override
    public int get_num_shields(){
        return number;
    }

    @Override
    public int get_sum_power(){
        return sumPower;
    }

    @Override
    public boolean isEmpty(){
        return number == 0;
    }
}
