import java.util.*;

class longsubstr {
    public static void main(String[] args) {
        String str = "abcadacacacac";
        int k = 3;
        String s="110101101101";
        // System.out.println(longsubstr(str, k));
        System.out.println(lonstrwatmostzero(s));
    }
    public static int lonstrwatmostzero(String s){
        int zc=0;
        int maxlen=0,l=0;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(ch=='0'){
                zc++;
            }
            while(zc>1){
                if(s.charAt(l)=='0'){
                    zc--;
                }
                l++;
            }
            maxlen=Math.max(maxlen,i-l+1);
        }
        return maxlen;
    }
    public static int longsubstr(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        int maxlen = 0, l = 0;

        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            // Shrink window until we have at most k distinct chars
            while (map.size() > k) {
                char leftChar = s.charAt(l);
                map.put(leftChar, map.get(leftChar) - 1);
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                l++;
            }

            maxlen = Math.max(maxlen, r - l + 1);
        }

        return maxlen;
    }
}
