import java.util.*;

class node {
    int data;
    node next;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Linkedlist {
    public node head;

    public void insertatend(int d) {
        node newnode = new node(d);
        if (head == null) {
            head = newnode;
        } else {
            node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newnode;
        }
    }

    public void atbeg(int d) {
        node newnode = new node(d);
        newnode.next = head;
        head = newnode;
    }

    public void display() {
        if (head == null) return;

        node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void atpos(int d, int p) {
        node newnode = new node(d);
        if (p <= 1 || head == null) {
            atbeg(d);
            return;
        }
        node temp = head;
        for (int i = 1; i < p - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        newnode.next = temp.next;
        temp.next = newnode;
    }
}

public class main12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Remove or use the line below only if you actually need a string input
        // String str = sc.nextLine();

        Linkedlist ll = new Linkedlist();

        int n = sc.nextInt();
        while (n >= 0) {
            ll.insertatend(n);
            n = sc.nextInt();
        }

        System.out.println("Initial list:");
        ll.display();

        ll.atbeg(0);
        ll.atpos(9, 2);

        System.out.println("After inserting at beginning and position 2:");
        ll.display();

        sc.close();
    }
}
