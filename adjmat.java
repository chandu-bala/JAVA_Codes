public class adjmat {
    public int[][] mat;
    private int v;
    adjmat(int v){
        this.v=v;
        mat= new int[v][v];
    }
    public void display(){
        int n=mat.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
    }
    public void addedge(int i,int j){
        mat[i][j]=1;
    }
    public void removeedge(int i,int j){
        mat[i][j]=0;
    }



    public static void main(String[] args) {
        adjmat g=new adjmat(4);
        g.addedge(0, 1);
        g.addedge(1, 2);
        g.addedge(1, 3);
        g.addedge(2, 3);

        g.display();
System.out.println();
System.out.println();
        g.removeedge(1, 3);
        g.addedge(0, 3);

        g.display();


        
    }
}
