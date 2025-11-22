import java.util.*;
public class PatternIndex {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        String p=sc.next();
        // System.out.println(findindex(s,p));    //INPUT: s=ABCDEF p=DEF OUTPUT: 4
        System.out.println(minmanp(s,p));

    }
    static int minmanp(String s,String p){
        int count=0;
        int[] char_count=new int[26];
        for(int i=0;i<s.length();i++){
            char_count[s.charAt(i)-'a']++;
        }
        for(int j=0;j<p.length();j++){
            char_count[p.charAt(j)-'a']--;
        }
        for(int i=0;i<26;i++){
            if(char_count[i]!=0){
                count+=Math.abs(char_count[i]);
            }
        }
        return count/2;
    }
    static int findindex(String s,String p){
        int i=0,j=0;
        while(i<s.length() && j<p.length()){
            if(s.charAt(i+j)==p.charAt(j)){
                j++;
            }
            else{
                i++;
            }
        }
        return i+1;
    }
}
