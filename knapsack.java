import java.util.*;
public class knapsack {
    
public static void knapsack(int c,int n,int[]a,int[]p,int[]w)
{
    int maxprofit=0;
    boolean b[]=new boolean[n];

    while(c>0)
    {
        int ind=findmax(p,b,n);
        if(w[ind]>c)
        {
            int num=p[ind]*c/(w[ind]);
            maxprofit+=num;
            c=0;
        }
        else{
            maxprofit+=p[ind];
            c=c-w[ind];
        }

    }
    System.out.println(maxprofit);
}

public static int findmax(int[]p,boolean[]b,int n)
{
    int max=0;
    int ind=0;
    for(int i=0;i<n;i++)
    {
        if(!b[i]&&p[i]>max)
        {
            max=p[i];
            ind=i;
        }
    }
    b[ind]=true;
    return ind;
}
public static void knapsackmin(int c,int n,int[]a,int[]p,int[]w)
{
    int maxprofit=0;
    boolean b[]=new boolean[n];

    while(c>0)
    {
        int ind=findmin(w,b,n);
        if(w[ind]>c)
        {
            int num=p[ind]*c/(w[ind]);
            maxprofit+=num;
            c=0;
        }
        else{
            maxprofit+=p[ind];
            c=c-w[ind];
        }

    }
    System.out.println(maxprofit);
}
public static int findmin(int[]w,boolean[]b,int n)
{
    int min=999;
    int ind=0;
    for(int i=0;i<n;i++)
    {
        if(!b[i]&&w[i]<=min)
        {
            min=w[i];
            ind=i;
        }
    }
    b[ind]=true;
    return ind;
}

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int c=sc.nextInt();
        int n=sc.nextInt();
        int a[] =new int[n];
        int p[]=new int[n];
        int w[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
            p[i]=sc.nextInt();
            w[i]=sc.nextInt();
        }
        knapsackmin(c,n,a,p,w);
    }
}
