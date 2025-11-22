import java.util.*;
public class ratandmaze {
    public static boolean findpath(int r,int i,int c,int j,int[][] path,int[][]a)
    {
        if(i==r-1&&j==c-1)
        {
            path[i][j]=1;
            return true;
        }
        if(isvalid(a,r,i,c,j))
        {
            path[i][j]=1;
            if(findpath(r, i+1, c, j, path, a)==true)
            {
                return true;
            }
            else if(findpath(r, i, c, j+1, path, a)==true)
            {
                return true;
            }
        }
        else{
        path[i][j]=0;
        }
        return false;
    }
    static boolean isvalid(int[][] a,int r,int i,int c, int j)
    {
        if(i>=0&&i<r&&j>=0&&j<c&&a[i][j]==1)
        {
            return true;
        }
        return false;
    }
    
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int [][] a=new int[r][c];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        int path[][]=new int[r][c];
        findpath(r, 0, c, 0, path,a);
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                System.out.print(path[i][j]);
            }
            System.out.println();
        }
    }
}
