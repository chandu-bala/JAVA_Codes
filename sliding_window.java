import java.util.*;
public class sliding_window {
    public static void main(String[] args){
        // maximum sum of a subarray of size k

        // int[] arr = {2, 1, 5, 1, 3, 2};
        // int k = 3;
        // maxsumofsubarray(arr,k);    //OUTPUT : 7
        // msosabrute(arr,k);


        // length of the longest subarray with sum ≤ k
        // int[] arr = {0, 3, 1, 2, 4, 3};
        // int k = 7;
        // maxlensubarray(arr,k);    //OUTPUT : 4

        // the smallest subarray with sum ≥ k
        // int[] arr = {2, 3, 1, 2, 4, 3};
        // int k = 7;
        // smallestsubwithsumk(arr,k);   OUTPUT : 2

        // the longest substring with at most one 0 
        // String s = "1101011";
        // longestsubwithatmostonezero(s);   OUTPUT : 4

        // Max Consecutive 1s with at most one 0 flip
        // int[] arr={1, 0, 1, 1, 0};
        // maxconsec1s(arr);   OUTPUT : 4 (1`1`110)

        // Longest Substring with At Most k Distinct Characters
        // String s = "abcadcacacaca";
        // int k = 3;
        // lonsubwithatmostkdistinctchar(s,k);   OUTPUT : 11

        // Longest Contiguous Subarray with Equal 0s and 1s
        // int []arr={0, 1, 1, 0, 1, 1, 1, 0};
        // longestsubwithequalzeroand1(arr);     OUTPUT : 4

        // Longest Subarray with Equal Letters and Digits
        String s="aa1a2b3ca";
        longwitdiglet(s);

    }
    public static void longwitdiglet(String s){
        int ps=0,st=0,e=0,maxlen=0;
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        for(int r=0;r<s.length();r++){
            ps+= Character.isDigit(s.charAt(r)) ? 1:-1;
            
            if(map.containsKey(ps)){
                int prevind=map.get(ps);
                if(r-prevind>maxlen){
                    maxlen=r-prevind;
                    st=prevind+1;
                    e=r;
                }
            }else{
                map.put(ps,r);
            }
        }
        System.out.println(s.substring(st,e+1));
        System.out.println(maxlen);
    }
    public static void  longestsubwithequalzeroand1(int[] arr){
        int l=0,maxlen=0;
        Map<Integer,Integer> map=new HashMap<>();
        int ps=0;
        map.put(0,-1);
        for(int r=0;r<arr.length;r++){
            ps+= arr[r]==0? -1:1;
            if(map.containsKey(ps)){
                maxlen=Math.max(maxlen,r-map.get(ps));
            }
            else{
                map.put(ps,r);
            }
        }
        System.out.println(maxlen);
    }
    public static void lonsubwithatmostkdistinctchar(String s,int k){
        int l=0,maxlen=0;
        Map<Character,Integer> map=new HashMap<>();
        for(int r=0;r<s.length();r++){
            char ch=s.charAt(r);
            map.put(ch,map.getOrDefault(ch,0)+1);

            while(map.size()>k){
                char lchar=s.charAt(l);
                map.put(lchar,map.get(lchar)-1);
                if(map.get(lchar)==0){
                    map.remove(lchar);
                }
                l++;
            }
            maxlen=Math.max(maxlen,r-l+1);
        }
        System.out.println(maxlen);

    }
    public static void maxconsec1s(int[] arr){

        int maxlen=0;
        int l=0,zc=0;
        for(int r=0;r<arr.length;r++){
            if(arr[r]==0){
                zc+=1;
            }
            while(zc>1){
                if(arr[l]==0){
                    zc--;
                }
                l++;
            }
            maxlen=Math.max(maxlen,r-l+1);
        }
        System.out.println(maxlen);
    }
    public static void longestsubwithatmostonezero(String s){
        int maxlen=0;
        int zeroc=0;
        int l=0;
        for(int r=0;r<s.length();r++){
            if(s.charAt(r)=='0'){
                zeroc++;
            }
            while(zeroc>1){
                if(s.charAt(l)=='0'){
                    zeroc-=1;
                }
                l++;
            }
            maxlen=Math.max(maxlen,r-l+1);
        }
        System.out.println(maxlen);
    }
    public static void smallestsubwithsumk(int[] arr,int k){
        int l=0,cs=0,minlen=Integer.MAX_VALUE;

        for(int r=0;r<arr.length;r++){
            cs+=arr[r];
            while(cs>=k){
                minlen=Math.min(minlen,r-l+1);
                cs-=arr[l];
                l+=1;
            }
        }
        System.err.println(minlen);
    }
    public static void maxlensubarray(int[] arr,int k){
        int len=0;
        int l=0;
        int cs=0;
        for(int r=0;r<arr.length;r++){
            cs+=arr[r];
            while(cs>k){
                cs-=arr[l];
                l+=1;
            }
            len=Math.max(len,r-l+1);
        }
        System.out.println(len);
    }
    public static void msosabrute(int[] arr,int k){
        int cs=0,maxsum=0;

        for(int i=0;i<=arr.length-k;i++){
            cs=0;
            for(int j=i;j<i+k;j++){
                cs+=arr[j];
            }
            maxsum=Math.max(maxsum,cs);
        }
        System.out.println(maxsum);
    }
    public static void maxsumofsubarray(int[] arr,int k){
        // int l=0;
        int s=0;
        int maxsum=0;

        //calculate the sum of the first window.
        for(int i=0;i<k;i++){
            s+=arr[i];
        }
        //find the sum of next subarray aby adding
        //  the next element and remmoving the elemnt that is exiting the window.
        for(int r=k;r<arr.length;r++){
            s+=arr[r]-arr[r-k];
            maxsum=Math.max(maxsum,s);
        }
        System.out.println(maxsum);
    }
}
