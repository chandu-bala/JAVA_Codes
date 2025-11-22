import java.util.*;
public class productsmallestpair {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int sum=sc.nextInt();
        System.out.println(product(n,a,sum));
    }
    static int product(int n,int[] a,int sum){
        int q=0,r=0;
        int res=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int j=i+1;
            while(i!=j && j<n){
                if(a[i]+a[j]<=sum){
                    if(res>a[i]+a[j]){
                        res=a[i]+a[j];
                        q=i;
                        r=j;
                    }
                }
                j++;
            }
        }
        return a[q]*a[r];
    }
}
