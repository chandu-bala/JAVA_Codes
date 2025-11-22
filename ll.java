import java.util.*;
class Node{
    int data;
    Node next;
    Node(int d)
    {
        this.data=d;
        this.next=null;
    }
}
public class ll{
    public Node head;
    public void atbeg(int d)
    {
        Node newnode=new Node(d);
        if(head==null)
        {
            head=newnode;
        }
        else{
            newnode.next=head;
            head=newnode;
        }
    }
    public void atend(int d)
    {
        Node newnode=new Node(d);
        if(head==null)
        {
            head=newnode;
        }
        else{
            Node temp=head;
            while(temp.next!=null)
            {
                temp=temp.next;
            }
            temp.next=newnode;
        }
    }
    public void atpos(int pos,int d)
    {
        Node newnode= new Node(d);
        if(head==null||pos==0)
        {
            head=newnode;
        }
        else{
            Node temp=head;
            for(int i=1;i<pos-1;i++)
            {
                temp=temp.next;
            }
            newnode.next=temp.next;
            temp.next=newnode;
        }
    }
    public void display()
    {
        Node temp=head;
        if(head==null)
        {
            System.out.println("Empty");
        }
        else{
            while(temp!=null)
            {
                System.out.print(temp.data+" ");
                temp=temp.next;
            }

        }
    }
    public void delstart()
    {
        if(head==null)
        {
            return;
        }
        else{
            head=head.next;
        }
    }
    public void delend()
    {
        if(head==null)
        {
            return;
        }
        else{
            Node temp=head;
            while(temp.next.next!=null)
            {
                temp=temp.next;
            }
            temp.next=null;
        }
    }
    public void delpos(int pos)
    {
        if(head==null||pos<=0)
        {
            return;
        }
        else{
            Node temp=head;
            for(int i=1;i<pos-1;i++)
            {
                temp=temp.next;
            }
            temp.next=temp.next.next;
        }
    }
    public void secondlastdel()
    {
        if(head==null||head.next==null)
        {
            System.out.println("Deletion of second last element is not possible");
        }
        else{
            Node temp=head;
            while(temp.next.next.next!=null)
            {
                temp=temp.next;
            }
            temp.next=temp.next.next;
        }
    }
    void delalter()
    {
        if(head==null)
        {
            return;
        }
        else{
            Node temp=head;
            while(temp!=null&&temp.next!=null)
            {
                temp.next=temp.next.next;
                temp=temp.next;
            }
        }
    }
    void evenodd()
    {
        Node temp=head;
        Node odd=temp;
        Node even=temp.next;
        Node temp1=even;
        while(even!=null&&odd!=null)
        {
            odd.next=even.next;
            odd=odd.next;
            even.next=odd.next;
            even=even.next;
        }
        odd.next=temp1;

    }
    void rotate(int k)
    {
        Node temp=head;
        int len=1;
        while(temp.next!=null)
        {
            temp=temp.next;
            len++;
        }
        temp.next=head;
        k=k%len;
        int rot=len-k;
        temp = head;
    for (int i = 1; i < rot; i++) {
        temp = temp.next;
    }
        head=temp.next;
        temp.next=null;
    }
    public boolean ispalin()
    {
        if(head==null||head.next==null)
        {
            return true;
        }
        else{
            Node slow=head;
            Node fast=head;
            while(fast!=null&&fast.next!=null)
            {
                slow=slow.next;
                fast=fast.next.next;
            }
            Node second=reverse(slow.next);
            slow.next=null;
            Node curr1=head;
            Node curr2=second;
            while(curr2!=null)
            {
                if(curr1.data!=curr2.data)
                {
                    return false;
                }
                curr1=curr1.next;
                curr2=curr2.next;
            }
            return true;
        }
    }
    public Node reverse(Node head)
    {
        if(head==null||head.next==null)
        {
            return head;
        }
        else{
            Node prev=null,curr=head,next=null;
            while(curr!=null)
            {
                next=curr.next;
                curr.next=prev;
                prev=curr;
                curr=next;
            }
            this.head=prev;
            return head;
        }
    }
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        ll l=new ll();
        int n=sc.nextInt();
        while(n>=0)
        {
            l.atend(n);
            n=sc.nextInt();
        }
        // l.atbeg(7);
        // l.atpos(2,9);
        l.display();
        System.out.println("");
        // l.delstart();
        // l.delend();
        // l.delpos(3);
        // l.secondlastdel();
        // l.delalter();
        // l.evenodd();
        // l.rotate(2);
        // l.display();
        boolean res=l.ispalin();
        System.out.println(res);

    }
}