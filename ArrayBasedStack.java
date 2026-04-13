import java.util.EmptyStackException;
public class ArrayBasedStack implements StackADT{
    private String[] stack;
    private int top;
    private final static int INITIAL_CAPACITY = 10;

    public ArrayBasedStack(){
        stack = new String[INITIAL_CAPACITY];
        top = -1;
    }
    @Override
    public void push(String item){
        if(top == stack.length-1){
            resizeArray();
        }
        stack[++top] = item;

    }
    @Override
    public String pop(){
        if(isEmpty()){
            throw new EmptyStackException();
        }
        String item = stack[top];
        top--;
        return item;
    }
    @Override
    public String peek(){
        if(isEmpty()){
            throw new EmptyStackException();

        }
        return stack[top];
    }
    @Override
    public boolean isEmpty(){
        return top == -1;
    }
    private void resizeArray(){
        String[] newArray = new String[stack.length*2];
        for(int i = 0; i <= top; i++){
            newArray[i] = stack[i];
        }
        stack = newArray;
    }

}