 class Node1{
    int val;
    Node next;
    Node1(int val){
        this.val=val;
    }
}
public class Linkedlist {
    public static void main(String[] args) {
        Node a=new Node(10);
      //  Node b=new Node(20);
      //  a.next=b;//linking  a->b( a is linked to b)
      //  System.out.println(a.next);
      //  System.out.println(b);
       // Node c=new Node(30);
        //Node d=new Node(40);
      Node1 temp=a;
       System.out.println(a);
       System.out.println(temp);
       
    }
}
