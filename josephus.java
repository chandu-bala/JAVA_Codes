import java.util.*;
public class josephus {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        // int n=7;
        // int k=3;
        // System.out.println(josh(n,k));
        int m=2;
        int n=m&0x0F;
        // System.out.println(Integer.toBinaryString(m));
        int r=3;
        int c=7;
        int[][] a=new int[r][c];
        System.out.println(a.length);
        System.out.println(a[0].length);
        // System.out.println(mane(m,0,n,0));
    }
    static int josh(int n,int k){
        if(n==1){
            return 1;
        }
        else{
            return (josh(n-1,k)+k-1)%n+1;
        }
    }

    //Total NUMBER OF PATHS IN A ( M X N ) MATRIX FROM 0,0 TO M,N 
    
    static int mane(int rows,int r,int cols,int c){
        if(r==rows-1 || c==cols-1){
            return 1;
        }
        else{
            return mane(rows,r+1,cols,c)+mane(rows,r,cols,c+1);
        }
    }
    
}