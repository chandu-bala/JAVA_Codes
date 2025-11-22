import java.util.*;
public class main1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Roman Number: "+roman(n));
        // System.out.println("nth digit of series as string is: "+nth(n));
        // String s=sc.next();
        // String p=sc.next();
        // System.out.println("Minimun manipulators req is: "+minmanp(s,p));
        // System.out.println("Pattern found at index: "+findptr(s,p));
        // pangram(s,p);
        // int n=sc.nextInt();
        // System.out.println("No.of steps combination: "+step(n));
        // int[] a=new int[n];
        // for(int i=0;i<n;i++){
        //     a[i]=sc.nextInt();

        // }
        // System.out.println("Total amount: "+HRP(a,n));
        // int[] a=find(arr1);
        // int n1=a.length;
        // for(int i=0;i<n1;i++){
        //     System.out.print(a[i]+" ");

        // }
        // System.out.println("Number of ele req: "+numreqtomakepalin(s));

    }
    private static String roman(int n){
        int num[]={1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] symbols={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder s=new StringBuilder();
        for(int i=0;i<num.length;i++){
            while(n>=num[i]){
                s.append(symbols[i]);
                n=n-num[i];
            }
        }
        return s.toString();
    }
    private static int nth(int n){
        StringBuilder s=new StringBuilder();
        int i=1;
        while(s.length()<n){
            s.append(i);
            i++;
        }
        return s.charAt(n-1)-'0';
    }
    static int minmanp(String s,String p){
        int n=s.length();
        int ch[]=new int[26];
        int count=0;
        for(int i=0;i<n;i++){
            ch[s.charAt(i)-'a']++;
        }
        for(int j=0;j<p.length();j++){
            ch[p.charAt(j)-'a']--;
        }
        for(int i=0;i<26;i++){
            if(ch[i]!=0){
                count+=Math.abs(ch[i]);
            }
        }
        return count/2;
    }
    public static int findptr(String s,String p){
        int i=0,j=0;
        while(i<s.length()&&j<p.length()){
            if(s.charAt(i+j)==p.charAt(j)){
                j++;
            }
            else{
                i++;
            }
        }
        return i;
    }
    public static int step(int n){
        if(n==0 || n==1){
            return 1;
        }
        if(n==2){
            return 2;
        }
        return step(n-1)+step(n-2)+step(n-3);
    }
    public static int HRP(int[] a,int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        int v1=a[0];
        int v2=Math.max(v1,a[1]);
        if(n==2){
            return v2;
        }
        int sum=0;
        for(int i=2;i<n;i++){
            sum=Math.max(a[i]+v1,v2);
            v1=v2;
            v2=sum;
        }
        return v2;
    }
    public static int numreqtomakepalin(String s){
        int n=s.length();
        int num=0;
        for(int i=0;i<n;i++){
            if(ispalin(s,i,n-1)){
                num=i;
                break;
            }
        }
        return num;
    }
    public static boolean ispalin(String s, int b,int e){
        while(b<e){
            char c1=s.charAt(b);
            char c2=s.charAt(e);
            if(c1!=c2){
                return false;
            }
            b++;
            e--;
        }
        return true;
    }
    public static int[] find(int[] a){
        int n=a.length;
        for(int i=n-1;i>=0;i--){
            if(a[i]<9){
                a[i]+=1;
                return a;
            }
            a[i]=0;
        }
        int[] a2=new int[n+1];
        a2[0]=1;
        return a2;
    }
    public static void pangram(String s,String p){
        char arr1[]=s.toCharArray();
        char arr2[]=p.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if(Arrays.equals(arr1,arr2)){
            System.out.println("Strings are pangram.");
        }
        else{
            System.out.println("Strings are not pangram.");
        }
    }

}
