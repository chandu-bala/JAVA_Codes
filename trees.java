import java.util.*;

class node{
    int data;
    node left;
    node right;
    node(int d){
        this.data=d;
        this.left=null;
        this.right=null;
    }
}
class trees {
    public static node create(String[] nodes){
        if(nodes.length==0 || nodes[0].equals("-1")){
            return null;
        }
        int d=Integer.parseInt(nodes[0]);
        node root=new node(d);
        Queue<node> q=new LinkedList<>();
        q.offer(root);
        int i=1;
        while(!q.isEmpty() && i<nodes.length){
            node curr=q.poll();
            if(!nodes[i].equals("-1") && i<nodes.length){
                curr.left=new node(Integer.parseInt(nodes[i]));
                q.offer(curr.left);
            }
            i++;
            if(!nodes[i].equals("-1") && i<nodes.length){
                curr.right=new node(Integer.parseInt(nodes[i]));
                q.offer(curr.right);
            }
            i++;

        }
        return root;

    }
    public static void print(node root){
        if(root==null){
            return;
        }
        print(root.left);
        System.out.print(root.data+" ");
        print(root.right);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String[] nodes=s.split(" ");
        node r=  create(nodes);
        print(r);
        
    }

}

