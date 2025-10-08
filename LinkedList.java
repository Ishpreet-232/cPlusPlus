public class LinkedList {
    private Node head;
    private Node tail;
    private int size;
    LinkedList(){
        head=tail=null;
        size=0;
    }
    public void addFirst(int data){
        Node n = new Node(data);
        n.next=head;
        head=n;
        if(size==0){
            tail=n;
        }
        size++;
    }
    public void addLast(int data){

    }
    public void addAt(int data,int index){

    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
}
