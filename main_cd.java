import java.util.*;
public class main_cd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s="*#*###*";
        // System.out.println(starhashprbm(s));     ip: **#*#### op: -1
        int arr[]={7,4,8,2,9};
        // System.out.println(greaterthanprevele(arr));  op: 3
        int r=3,c=3;
        int spaces[]={1,0,0,0,1,1,1,1,1,};
        // System.out.println(maxrow(spaces,r,c)); 
        int e[]={3,5,2,0};
        int l[]={0,2,4,4};
        int h=4;
        // System.out.println(maxguestsarrivedattime(e,l,h)); op: 6
        char baloons[]= {'a', 'b', 'b', 'b', 'c', 'c', 'c', 'a', 'f', 'c'};
        // System.out.println(oddbaloons(baloons));  op: b
        int[] o2levels={95,
            92,
            95,
            92,
            90,
            92,
            90,
            92,
            90};
        // fitstud(o2levels);
        String str="All the best";
        int key=1;
        // ceaser(str,key);  op: Bmm uif cftu
        String[] places={"TH" , "GA", "IC" , "HA" , "TE", "LU" ,"NI","CA"};
        int[] rate={800,600,750,900,1400,1200,1100,1500};
        String start="NI";
        String end="HA";
        System.out.println(fare(start, end, places, rate));

    }
    static float fare(String sou,String des,String[] p,int[] r){
        int s=0,e=0;
        for(int i=0;i<p.length;i++){
            if(p[i].equals(sou)){
                s=i;
            }
            if(p[i].equals(des)){
                e=i;
            }
        }
        int i=s+1;
        int dist=0;
        while(i!=e+1){
            dist=dist+r[i];
            i=(i+1)%8;
        }
        return (float) Math.ceil(dist * 0.005);


    }
    static void ceaser(String s,int k){
        char[] c=s.toCharArray();
        
        for(int i=0;i<c.length;i++){
            char res;
            if(c[i]>='A' && c[i]<='Z'){
                System.out.print((char)((c[i]-'A'+k)%26+'A'));
            }
            else if(c[i]>='a' && c[i]<='z'){
                System.out.print((char)((c[i]-'a'+k)%26 + 'a'));
            }
            else{
                System.out.print(c[i]);
            }

        }
    }
    static void fitstud(int[] o2){
        int[] res=new int[3];
        for(int i=0;i<3;i++){
            int avg1=(o2[i]+o2[i+3]+o2[i+6])/3;
            res[i]=avg1;
        }
        int maxavg=0;
        for(int a:res){
            if(maxavg<a){
                maxavg=a;
            }
        }
        for(int i=0;i<res.length;i++){
            if(res[i]==maxavg){
                System.out.println("Trainee Number : "+(i+1));
            }
        }

        
    }
    static char oddbaloons(char[] baloons){
        int[] count=new int[26];
        for(int i=0;i<baloons.length;i++){
            count[baloons[i]-'a']++;
        }
        char res='\0';
        for(int j=0;j<26;j++)
        {
            if(count[j]%2!=0){
                res=(char)(j+'a');
                break;
            }
        }
        return res;
    }
    static int maxguestsarrivedattime(int[] e,int[] l,int h){
        int max=0;
        int sum=0;
        for(int i=0;i<h;i++){
            sum+=e[i]-l[i];
            max=Math.max(sum,max);
        }
        return max;
    }
    static int greaterthanprevele(int[] arr){
        int c=1;
        int maxle=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>maxle){
                c++;
                maxle=arr[i];
            }
        }
        return c;
        
    }
    static int starhashprbm(String s){
        int sc=0;
        int hc=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='*'){
                sc++;
            }
            else if(c=='#'){
                hc++;
            }

        }
        return sc-hc;
    }
}
