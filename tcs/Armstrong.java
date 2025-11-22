import java.util.*;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // int n=154;
        int arr[]={153, 370, 371, 407, 1634, 8208, 9474, 54748};   // OUTPUT : all true sinc all are armstrong.
        for(int n: arr){
            // System.out.println(isarmstrong(n));
        }



        String s="adabaccaab";
        // System.out.println(charrepeat(s));  //OUTPUT :  a5b2c2d1
        
        String sentence="Kalyani Goverment  Engineering College" ; 


        // System.out.println(countwords(sentence));  // OUTPUT [Kalyani, Goverment, , Engineering, College]    4


        String sent="Hello world! Hello everyone, hello again.hello";
        String word="hello";
        // System.out.println(wordcount(sent,word));   //   3

        int[] nums={1, 2, 2, 1};
        // System.out.println(majorityele(nums));  // majority ele gret than n/2 is -1.

        String str="bbcddefffcca";
        System.out.println(rmvdup(str));
    }
    public static String rmvdup(String str){
        Set<Character> set=new HashSet<>();
        StringBuilder res=new StringBuilder();
        for(char ch: str.toCharArray()){
            if(!set.contains(ch)){
                set.add(ch);
                res.append(ch);
            }
        }
        return res.toString();
    }
    public static int majorityele(int[] nums){

        Map<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()>nums.length/2){
                
                return entry.getKey();
            }
        }
        return -1;
    }
    public static int wordcount(String sent, String word){
        int c=0;

        for(String w: sent.split(" ")){
            if(w.toLowerCase().equals(word.toLowerCase())){
                c++;
            }
        }
        return c;
    }
    public static int countwords(String sent){
        
        // System.out.println(sent);
        int c=0;
        String[] words=sent.split(" ");
        System.out.println(Arrays.toString(words));
        for(String word:words){
            if(!word.equals("")){
                c++;
            }
        }
        return c;
    }
    static String charrepeat(String s){
        Map<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch, 0)+1);
        }
        PriorityQueue<Map.Entry<Character,Integer>> pq=new PriorityQueue<>((a,b) -> b.getValue().compareTo(a.getValue()));
        StringBuilder res=new StringBuilder();
        pq.addAll(map.entrySet());
        while(!pq.isEmpty()){
            Map.Entry<Character,Integer> entry=pq.poll();
            res.append(entry.getKey()).append(entry.getValue());
        }
        // System.out.println(pq);
        return res.toString();

        
        // System.out.println(map.entrySet());

        // return null;
    }
    public static boolean isarmstrong(int n){
        int sum=0,t=n;

        while(t>0){
            int let=t%10;
            sum+=Math.pow(let,(double)String.valueOf(n).length());
            t/=10;
        }
        return sum==n;
    }
}

