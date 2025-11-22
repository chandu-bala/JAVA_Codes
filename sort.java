import java.util.Scanner;

public class sort {
    static void selection(int [] a)
    {
        int n=a.length;
        for(int i=0;i<n-1;i++)
        {
            int min=i;
            for(int j=i+1;j<n;j++)
            {
                if(a[j]<a[min])
                {
                    min=j;
                }
            }
            int temp=a[min];
            a[min]=a[i];
            a[i]=temp;
        }
    }
    static void bubble(int [] a)
    {
        int n=a.length;
        int temp;
        for(int i=0;i<n-1;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(a[i]>a[j])
                {
                    temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
    }
    static void insertion(int []a)
    {
        int n=a.length;
        for(int i=1;i<n;i++)
        {
            int k=a[i];
            int j=i-1;
            while(j>=0&&a[j]>k)
            {
                a[j+1]=a[j];
                j=j-1;
            }
            a[j+1]=k;
        }
    }
    
    static void print(int [] a)
    {
        int n=a.length;
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        // selection(a);
        // bubble(a);
        insertion(a);
        print(a);
    }
    
}
