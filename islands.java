class islands{
    public static void main(String[] args){
        int[][] grid={{1,0,0,1,0},{0,1,0,0,0},{0,1,0,1,0},{0,0,0,0,0},{1,0,1,0,1}};
        int m=grid.length;
        int n=grid[0].length;
        int c=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1 && isIsland(grid,m,n,i,j)){
                    c++;
                }
            }
        }
        System.out.println(c);
    }
    static boolean isIsland(int[][] grid,int m,int n, int i,int j){
        if(i>=m || j>=n ||i<0 || j<0|| grid[i][j]==1){
            return false;
        }
        
        isIsland(grid,m,n,i+1,j);
        isIsland(grid,m,n,i,j+1); 
        isIsland(grid,m,n,i-1,j);
        isIsland(grid,m,n,i,j-1);
        return true;
    }
}