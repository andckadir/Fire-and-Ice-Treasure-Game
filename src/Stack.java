public class Stack {
    private int top;
    private Object []elements;

    public Stack(int capacity){
        elements=new Object[capacity];
        top=-1;
    }

    public void push(Object element){
        if (!isFull()){
            top++;
            elements[top]=element;
        }
        else {
            System.out.println("Stack overflow!!!");
        }

    }

    public Object pop(){
        if (!isEmpty()) {
            Object data = elements[top];
            elements[top]=null;
            top--;
            return data;
        }
        else {
//            System.out.println("Stack is empty!!!");
            return null;
        }
    }

    public Object peek(){
        if (!isEmpty()) {
            return elements[top];
        }
        else {
//            System.out.println("Stack is empty!!!");
            return null;
        }
    }

    public Boolean isFull(){
        if (top== elements.length-1){
            return true;
        }
        else {
            return false;
        }
    }

    public Boolean isEmpty(){
        if (top==-1){
            return true;
        }
        else {
            return false;
        }
    }

    public int size(){
        return top +1;
    }
}
