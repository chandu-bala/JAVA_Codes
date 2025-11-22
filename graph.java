import java.util.*;

public class graph {
    static void  bfs(int[][] a,int v)
    {
        Queue<Integer> q=new LinkedList<>();
        boolean vis[]=new boolean[v];
        vis[0]=true;
        q.add(0);
        for(int i=0;i<v;i++)
        {
            for(int j=0;j<v;j++)
            {
                if(a[i][j]==1&&vis[j]==false)
                {
                        q.add(j);
                        vis[j]=true;   
                }
            }
        }
        while(!q.isEmpty())
        {
            System.out.print(q.poll());
        }
    }
    public static void dfs(int[][]g,int v)
    {
        boolean b[]=new boolean[v];
        for(int i=0;i<v;i++)
        {
            if(!b[i])
            {
                dfsutil(g,i,b,v);
            }
        }
    }
    public static void dfsutil(int[][]g,int curr,boolean[] b,int v)
    {
        b[curr]=true;
        System.out.print(curr+" ");
        for(int i=0;i<v;i++)
        {
            if(g[curr][i]==1&&!b[i])
            {
                dfsutil(g,i,b,v);
            }
        }

    }
    public static void main(String [] args)
    {
        Scanner sc =new Scanner(System.in);
        graph g=new graph();
        int v=sc.nextInt();
        int e=sc.nextInt();
        
        // int m[][] =new int[v][v];
        ArrayList<ArrayList<Integer>> al=new ArrayList<>(v);
        for(int i = 0; i < v; i++) {
            al.add(new ArrayList<Integer>());
        }
        for(int i=0;i<e;i++)
        {
            int s=sc.nextInt();
            int d=sc.nextInt();
            al.get(s).add(d);
            al.get(d).add(s);
            // m[s][d]=1;
            // m[d][s]=1;
        }
        for(int i = 0; i < v; i++)
        {
            System.out.print("Vertex "+i + " : ");
            for(int j = 0; j < al.get(i).size(); j++)
            {
                System.out.print(al.get(i).get(j) + " ");
            }
            System.out.println();
        }
        // for(int i=0;i<v;i++)
        // {
        //     for(int j=0;j<v;j++)
        //     {
        //         System.out.print(m[i][j]+" ");
        //     }
        //     System.out.println("");
        // }
        // g.bfs(m,v);
        // g.dfs(m,v);

    }
}
