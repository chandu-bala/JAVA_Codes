import java.util.*;

public class dijkstras {
    static void dijkstras(int n, int[][] a, int s) {
        int[] vis = new int[n];
        int[] dis = new int[n];
        
        for (int i = 0; i < n; i++)
            dis[i] = a[s][i];
        
        vis[s] = 1;
        dis[s] = 0;
        
        for (int i = 1; i < n; i++) {
            int u = -1;
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                if (vis[j] == 0 && dis[j] < min) {
                    min = dis[j];
                    u = j;
                }
            }
            if (u == -1)
                break;
            
            vis[u] = 1;
            
            for (int v = 0; v < n; v++) {
                if (vis[v] == 0 && a[u][v] != 0 &&dis[u] != Integer.MAX_VALUE&& dis[u] + a[u][v] < dis[v]) {
                    dis[v] = dis[u] + a[u][v];
                }
            }
        }
        
        for (int i = 0; i < n; i++) {
            if (i!= s) {
                System.out.print(s+" "+dis[i] + " ");
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt(); // Number of vertices
        int m = scanner.nextInt(); // Number of edges
        int[][] a = new int[n][n]; // Adjacency matrix
        
        // Constructing the adjacency matrix
        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            int w = scanner.nextInt();
            a[u][v] = w;
            a[v][u] = w; // Assuming undirected graph
        }
        
        int source = scanner.nextInt(); // Source vertex
        dijkstras(n, a, source);
    }
}
