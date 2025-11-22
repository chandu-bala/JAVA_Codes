import java.util.*;
public class tcsq1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println(totalcost(n,a));
    }
    static int totalcost(int n,int[] a){
        PriorityQueue<Integer> q=new PriorityQueue<>();
        for(int num:a){
            q.add(num);
        }
        int cost=0;
        while(q.size()>1){
            int w1=q.poll();
            int w2=q.poll();

            int sum=w1+w2;
            cost+=sum;
            q.add(sum);
        }
        return cost;
    }
}
