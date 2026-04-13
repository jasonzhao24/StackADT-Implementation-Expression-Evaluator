import java.util.EmptyStackException;
public class LinkedListBasedStack implements StackADT{
    private static class Node{
        String data;
        Node next;
        Node(String data){
            this.data = data;
        }
    }
    private Node top;

    @Override
    public void push(String item){
        Node newNode = new Node(item);
        newNode.next = top;
        top = newNode;
    }

    @Override
    public String pop(){
        if(isEmpty()){
            throw new EmptyStackException();
        }
        String data = top.data;
        top = top.next;
        return data;
    }
    @Override
    public String peek(){
        if(isEmpty()){
            throw new EmptyStackException();
        }
        return top.data;
    }
    @Override
    public boolean isEmpty(){
        return top == null;
    }
}