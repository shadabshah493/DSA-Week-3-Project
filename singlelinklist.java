package lab4;

class Node{
    int data;
    Node next=null;

    Node(int data){
        this.data=data;
    }
}
public class singlelinklist {
    public static void main(String[] args) {
        Node a=new Node(3);
        Node b=new Node(5);
        Node c=new Node(9);
        Node d=new Node(2);

        a.next=b;
        b.next=c;
        c.next=d;

        Node temp=a;
        while (temp!=null){
            System.out.println(temp.data+"");
            temp=temp.next;
        }

    }
}
