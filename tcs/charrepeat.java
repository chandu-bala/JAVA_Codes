public class charrepeat {
    public static void main(String[] args) {
        String s="aabbccdbbc";

        StringBuilder res=new StringBuilder();
        int k=0,count=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(k);
            if(ch==s.charAt(i)){
                count++;
            }else{
                res.append(ch).append(count);
                k=i;
                count=1;
            }
        }
        res.append(s.charAt(k)).append(count);
        System.out.println(res.toString());
    }
}
