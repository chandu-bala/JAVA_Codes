import java.util.*;
public class binarynumoperation {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(eval(s));
    }
    public static int eval(String s){
        if(s==null) return -1;
        int n=s.length();
        int res=s.charAt(0)-'0';
        for(int i=0;i<n-1;i=i+2){
            res=perop(res,s.charAt(i+1),s.charAt(i+2));
        }
        return res-'0';
    }
    public static int perop(int start,char o,char end){
        int res=0;
        switch (o) {
            case 'A':
                res=start&end;
                break;
            case 'B':
                res=start | end;
                break;
            case 'C':
                res=start^end;
                break;
            default:
                break;
        }
        return res;
    }
}
