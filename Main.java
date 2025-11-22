import java.util.Scanner;

public class Main {
    // static int findPath(int r, int i, int c, int j, int path[][], int a[][]) {
    //     if (r == 0 || c == 0) {
    //         return 0; // Empty grid, no path
    //     }
    //     if (a[i][j] == 0 || i < 0 || j < 0 || i >= r || j >= c) {
    //         return 0;
    //     }
    //     if (i == r - 1 && j == c - 1) {
    //         path[i][j] = 1;
    //         return 1;
    //     }
    //     path[i][j] = 1;
    //     if (findPath(r, i + 1, c, j, path, a) == 1 || findPath(r, i, c, j + 1, path, a) == 1) {
    //         return 1;
    //     }
    //     path[i][j] = 0;
    //     return 0;
    // }

    // public static void printPath(int path[][]) {
    //     for (int[] row : path) {
    //         for (int cell : row) {
    //             System.out.print(cell + " ");
    //         }
    //         System.out.println();
    //     }
    // }
    static int maxamount(int a[],int n)
    {
        if(n==0){
            return 0;
        }
        int v1=a[0];
        if(n==1){
            return v1;
        }
        int v2=Math.max(a[1],v1);
        if(n==2)
        {
            return v2;
        }
        else
        {
            int max=0;
            for(int i=2;i<n;i++)
            {
                max=Math.max(a[i]+v1,v2);
                v1=v2;
                v2=max;

            }
            return max;

        }
    }
    int rob(int a[],int n)
    {
        if(n<=0)
        {
            return 0;
        }
        else{
            return Math.max(rob(a,n-2)+a[n],rob(a,n-1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // int c = sc.nextInt();
        // int a[][] = new int[r][c];
        // for (int i = 0; i < r; i++) {
        //     for (int j = 0; j < c; j++) {
        //         a[i][j] = sc.nextInt();
        //     }
        // }
        // int path[][] = new int[r][c];
        // if (findPath(r, 0, c, 0, path, a) == 1) {
        //     printPath(path);
        // } else {
        //     System.out.println("No Path exists");
        // }
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();

        }
        System.out.println(maxamount(a,n));
    }
}
