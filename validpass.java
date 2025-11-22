import java.util.*;
public class validpass {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(eval(s));
    }
    public static int eval(String s){
        int n=s.length();
        if(n<4)  {return 0;}
        if(s.charAt(0)>='0' && s.charAt(0)<='9'){
            return 0;
        }
        int cap=0;
        int num=0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)==' ' || s.charAt(i)=='/'){
                return 0;
            }
            if(s.charAt(i)>='A' && s.charAt(i)<='Z'){
                cap++;
            }
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                num++;
            }
        }
        if(num>0 && cap>0){
            return 1;
        }
        else{
            return 0;
        }
    }
}
