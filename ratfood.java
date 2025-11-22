import java.util.*;
public class ratfood {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int u=sc.nextInt();
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println(findtotal(r,u,n,a));
    }
    static int findtotal(int r,int u,int n,int[] a){
        int total=r*u;
        int sum=0;
        int c=0;
        if(a==null) return -1;
        for(int i=0;i<n;i++){
            if(sum>total){
                c=i;
                break;
            }
            else{
                sum+=a[i];
            }

        }
        return c;
    }
}
