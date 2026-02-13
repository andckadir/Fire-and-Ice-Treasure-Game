import java.io.BufferedWriter;
import java.io.IOException;

public class DoubleLinkedList {

    public class Node {
        private int score;
        private Node next;
        private Node prev;
        private String name;

        public Node(int score,String name){
            this.score=score;
            this.name=name;
            this.next=null;
            this.prev=null;
        }

        public int getScore() {
            return score;
        }

        public void setScore(int score) {
            this.score = score;
        }

        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }

        public Node getPrev() {
            return prev;
        }

        public void setPrev(Node prev) {
            this.prev = prev;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }


    private Node head;
    private Node tail;

    public DoubleLinkedList(){
        head=null;
        tail=null;
    }

    public void add(int score,String name){
        Node newNode=new Node(score,name);
        if (head==null && tail==null){
            head=newNode;
            tail=newNode;
        }

        else {
            if (score>head.getScore()){
                newNode.setNext(head);
                head.setPrev(newNode);
                head=newNode;
            }

            else {
                Node temp=head;
                while (temp.getNext()!=null && score < temp.getNext().getScore()){
                    temp=temp.getNext();
                }
                newNode.setPrev(temp);
                newNode.setNext(temp.getNext());
                if (temp.getNext()!=null){
                    temp.getNext().setPrev(newNode);
                }
                else {
                    tail=newNode;
                }
                temp.setNext(newNode);
            }
        }

    }

    public int size(){
        Node temp=head;
        int counter=0;
        while (temp!=null){
            counter++;
            temp=temp.getNext();
        }
        return counter;
    }

    public void display(){
        int x=1;
        Node temp=head;
        Game.cnsl.getTextWindow().setCursorPosition(1,1);
        Game.cnsl.getTextWindow().output("-----High Score Table-----",Game.Dark_Green);
        while (temp!=null){
            Game.cnsl.getTextWindow().setCursorPosition(1,1+x);
            Game.cnsl.getTextWindow().output(x+"-"+temp.getScore()+" "+temp.getName(),Game.Dark_Green);
            temp=temp.getNext();
            x++;
        }
        Game.cnsl.getTextWindow().setCursorPosition(40,5+x);
    }

    public void save(BufferedWriter bWriter) throws IOException {
        Node temp=head;
        while (temp!=null){
            bWriter.write(temp.getScore()+" "+temp.getName());
            bWriter.newLine();
            temp=temp.getNext();
        }
    }

    public  boolean search(String name){
        boolean isExist=false;
        Node temp=head;
        while (temp!=null){
            if (name.equalsIgnoreCase(temp.getName())){
                isExist=true;
            }
            temp=temp.getNext();
        }
        return isExist;
    }

    public void update(String name,int newScore){
        Node temp=head;
        Node previous=null;
        if (newScore>head.getScore()){
            head.setScore(newScore);

        }
        else {
            while (temp != null) {
                if (name.equalsIgnoreCase(temp.getName()) && newScore > temp.getScore()) {
                    previous.setNext(temp.getNext());
                }
                previous = temp;
                temp = temp.getNext();
            }
            if (!search(name)) {
                add(newScore, name);
            }
        }
    }

}

