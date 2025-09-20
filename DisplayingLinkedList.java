class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
}


public class DisplayingLinkedList {
    public static void print(Node head){
        Node temp=head;
     while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
          }

    
    
    }
    public  static void display(Node head){// >-print linked list in reverse order
      if(head==null)
        return;
        display(head.next);
        System.out.println(head.val+" ");
      
    }
    public static void main(String[] args) {
        Node a=new Node(10);
        Node b=new Node(20);
        Node c=new Node(30);
        Node d=new Node(40);
        Node e=new Node(50);
        Node f=new Node(60);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        display(a);

       
      //  for(int i=0;i<=6;i++){//instead of this use while loop and make the condition as 
                               //while(temp!=null){}
        //    System.out.println(temp.val);
      //      temp=temp.next;
          
        }


    }
