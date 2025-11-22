import java.util.Scanner;

public class prims {
    public static void primsalgo(int[][] g,int v)
    {
        boolean vis[]=new boolean[v];
        int ne=1;
        int a=0;
        int b=0;
        int min;
        int mincost=0;
        vis[0]=true;
        while(ne<v)
        {
            min=999;
            for(int i=0;i<v;i++)
            {
                if(vis[i])
                {
                    for(int j=0;j<v;j++)
                    {
                        if( g[i][j]<min&&!vis[j])
                        {
                            min=g[i][j];
                            a=i;
                            b=j;
                        }
                    }
                }
            }
            if(vis[a]&&!vis[b])
            {
                System.out.println("Edge "+ ne++ +":("+a+","+b+")"+min);
                mincost+=min;
                vis[b]=true;
            }
            g[a][b]=g[b][a]=999;
        }
        System.out.println("Minimum cost: "+mincost);

    }
    static boolean connected(boolean[] b,int v)
    {
        for(int i=0;i<v;i++)
        {
            if(!b[i])
            {
                return false;
            }
        }
        return true;
    }
    public static void main(String [] args)
    {
        Scanner sc =new Scanner(System.in);
        graph g=new graph();
        int v=sc.nextInt();
        int e=sc.nextInt();
        
        // int m[][] =new int[v][v];
        // for(int i=0;i<v;i++)
        // {
        //     for(int j=0;j<v;j++)
        //     {
        //         m[i][j]=999;
        //     }
        // }
        // for(int i=0;i<e;i++)
        // {
        //     int s=sc.nextInt();
        //     int d=sc.nextInt();
        //     int w=sc.nextInt();
        //     m[s][d]=w;
        //     m[d][s]=w;
        // }
        // for(int i=0;i<v;i++)
        // {
        //     for(int j=0;j<v;j++)
        //     {
        //         System.out.print(m[i][j]+" ");
        //     }
        //     System.out.println("");
        // }
        prims p=new prims();
        // p.primsalgo(m,v);
        boolean vis[]=new boolean[v];
        for(int i=0;i<e;i++)
        {
            int s=sc.nextInt();
            int d=sc.nextInt();
            vis[s]=true;
            vis[d]=true;
        }
        System.out.println(p.connected(vis,v));
}
}
