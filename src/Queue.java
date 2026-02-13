public class Queue {
    private int rear,front;
    private Object[]elements;
    public  Queue(int capacity){
        rear=-1;
        front=0;
        elements=new Object[capacity];
    }

    public void enQueue(Object data){
        if (!isFull()) {
            rear = (rear + 1) % elements.length;
            elements[rear] = data;
        }
        else {
//            System.out.println("Queue overflow!!!");
        }
    }

    public Object deQueue(){
        if (!isEmpty()) {
            Object data = elements[front];
            elements[front] = null;
            front = (front + 1) % elements.length;
            return data;
        }
        else {
//            System.out.println("Queue is empty!!!");
            return null;
        }
    }

    public Object peek(){
        if (!isEmpty()) {
            return elements[front];
        }
        else {
//            System.out.println("Queue is empty!!!");
            return null;
        }
    }

    public Boolean isEmpty(){
        if (elements[front]==null){
            return true;
        }
        else {
            return false;
        }
    }

    public Boolean isFull(){
        if ((rear+1)%elements.length==front && elements[front]!=null &&elements[rear]!=null){
            return true;
        }
        else {
            return false;
        }
    }

    public int size(){
        if (elements[front]==null){
            return 0;
        }
        else {
            if (rear>=front){
                return rear-front+1;
            }
            else {
                return elements.length-(front-rear)+1;
            }
        }
    }
}
