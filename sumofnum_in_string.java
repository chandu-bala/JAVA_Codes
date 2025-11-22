
import java.util.Arrays;

public class sumofnum_in_string {
    public static void main(String[] args) {
        String s="1bgb4hrh68"; // OUTPUT : 19
        // System.out.println(sumofnumbers(s));

        String str="abce";      //OUTPUT : minop req are :2
        // System.out.println(minop(str));  

        int n=50;
        seiveoferanthesis(n);
    }
    static void seiveoferanthesis(int n){
        boolean[] isprime=new boolean[n+1];
        Arrays.fill(isprime,true);

        isprime[0]=isprime[1]=false;

        for(int i=2;i<=n;i++){
            if(isprime[i]==true){
                for(int j=i*i;j<=n;j+=i){
                    isprime[j]=false;
                }
            }
        }

        for(int i=0;i<=n;i++){
            if(isprime[i]==true){
                System.out.print(i+" ");
            }
        }
    }
    static int minop(String s){
        for(int i=0;i<s.length();i++){

            if(ispalin(s.substring(i))){
                return i;
            }
        }
        return s.length()-1;
    }
    static boolean ispalin(String str){
        int s=0;
        int e=str.length()-1;
        while(s<e){
            if(str.charAt(s)!=str.charAt(e)){
                return false;
            }
            s++;
            e--;
        }
        return true;

    }
    static int sumofnumbers(String s){
        int sum=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                sum+=ch-'0';
            }
        }
        return sum;
    }
}
