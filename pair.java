import java.util.*;
import java.lang.*;
public class pair {
    static int password(String s)
    {
        int n=s.length();
        if(n<4){
            return 0;
        }
        if(s.charAt(0)>='0' && s.charAt(0)<='9'){
            return 0;
        }
        int c=0;
        int num=0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)>='A' && s.charAt(i)<='Z'){
                c++;
            }
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                num++;
            }
            if(s.charAt(i)==' ' && s.charAt(i)=='/'){
                return 0;
            }
        }
        if(c>0 && num>0 ){
            return 1;
        }
        else{
            return 0;
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();
        int res = s.charAt(0);
        for(int i=1;i<n;i++){
            if(s.charAt(i) == 'A'){
                res=res&s.charAt(i+1);
            }
            else if(s.charAt(i)=='B'){
                res=res|s.charAt(i+1);
            }
            else if(s.charAt(i)=='C'){
                res=res^s.charAt(i+1);
            }
        }
        System.out.println(res);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        // int r=sc.nextInt();
        // int u=sc.nextInt();
        // int n1=sc.nextInt();
        // int[] a1=new int[n1];
        // for(int i=0;i<n1;i++){
        //     a1[i]=sc.nextInt();
        // }
        // int m=r*u;
        // for(int i=0;i<n1;i++){
        //     m-=a1[i];
        //     if(m<0){
        //         System.out.println(i+1);
        //         break;
        //     }
        //     // System.out.println(m);
        // }
        // // System.out.println(c);
        // int n=s.length();
        // int res=s.charAt(0)-'0';
        // for(int i=1;i<n;i=i+2){
        //     if(s.charAt(i)=='A'){
        //         res=res&s.charAt(i+1)-'0';
        //     }
        //     else if(s.charAt(i)=='B'){
        //         res=res | s.charAt(i+1)-'0';
        //     }
        //     else if(s.charAt(i)=='C'){
        //         res=res ^ s.charAt(i+1)-'0';
        //     }
        //     else{
        //         System.out.println("-1");
        //     }
        // }
        // System.out.println(res);
        // int n1=sc.nextInt();
        // int[] a1=new int[n1];
        
        // for(int i=0;i<n1;i++){

        //     a1[i]=sc.nextInt();
        // }
        // int sum=0;
        // for(int i=0;i<n1;i++){
        //     if(a1[i]%2!=0){
        //         sum+=a1[i];
        //     }
        // }
        // System.out.println(sum);
        // int n2=sc.nextInt();
        // int[] a2=new int[n2];
        
        // for(int i=0;i<n2;i++){

        //     a2[i]=sc.nextInt();
        // }
        // eval(n1,a1,n2,a2);
    }
    static void eval(int n1,int[] a1,int n2,int[] a2){
        int c=0;
        int ind=0;
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                while(j<n2 && j>ind){
                    if(a1[i]==a2[j]){
                        c++;
                        ind=j;
                    }
                    j++;
                }
            }
        }
        System.out.println(c);
    }
    static void eval(int n,int[] a){
        int c=0;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(a[i]>a[j]){
                    c++;
                }
            }
        }
        System.out.println(c);
    }
}
