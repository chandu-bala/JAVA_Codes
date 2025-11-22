import java.util.*;
public class subarraysum {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[] =new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();

        }
        int s=sc.nextInt();
        int dp[][]=new int[n][s+1];
        
        for(int i=0;i<n;i++)
        {
            dp[i][0]=1;
        }
        for(int j=0;j<s+1;j++)
        {
            if(j==a[0])
            {
                dp[0][j]=1;
            }
            else{

                dp[0][j]=0;
            }
        }
        for(int i=1;i<n;i++)
        {
            for(int j=1;j<s+1;j++)
            {
                if(a[i]>j)
                {
                    dp[i][j]=dp[i-1][j];
                }
                if(dp[i-1][j]==1)
                {
                    dp[i][j]=1;
                }
                else
                {
                    int k=j-a[i];
                    dp[i][j]=dp[i-1][k];
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<s+1;j++)
            {
                System.out.print(dp[i][j]);
            }
            System.out.println();
        }

    }
}
