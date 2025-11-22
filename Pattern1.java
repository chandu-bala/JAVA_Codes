import java.util.*;
// public class new1 {
//     static int ways(int n)
//     {
//         if(n==0||n==1)
//         {
//             return 1;
//         }
//         if(n==2)
//         {
//             return 2;
//         }
//         else
//         {
//             return ways(n-1)+ways(n-2)+ways(n-3);
//         }
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         System.out.println(ways(n));
    
// }
// }
import java.util.*;

class Pattern1 {  // Class name updated to "Pattern"
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        int n=4;
        // rightTrianglePattern(n);
        // mirrorrighttriangle(n);
        // inverttriangle(n);
        // mirrorinvertriangle(n);
        // triangle(n); //{  *  }{ * * }{ * * * }
        // oddseqtriangle(n); // {  *  }{ *** }{ ***** }
        // diamondstar(n);

        //NUMBERS

        // rightnum(n);{1   }{12  }{123 }{1234}
        mirrorrightnum(n); //{    1}{   12}{ 123}{1234}
        System.out.println();
        numtriangle(n);
    }

    static void numtriangle(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
                System.out.print(i+1 + " ");
            }
            System.out.println();
        }
    }
    static void mirrorrightnum(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++)
            {
                System.out.print(j+1);
            }
            System.out.println();
        }
    }
    static void rightnum(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
    }
    static void diamondstar(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<(2*i - 1);j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n-2;i>0;i--){
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<(2*i - 1);j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void oddseqtriangle(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<(2*i - 1);j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void triangle(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
    static void rightTrianglePattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void mirrorrighttriangle(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<=n-i;j++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void inverttriangle(int n){
        for(int i=n;i>0;i--){
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void mirrorinvertriangle(int n){
        for(int i=n;i>0;i--){
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

