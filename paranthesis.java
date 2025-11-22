public class paranthesis {
    public static void main(String[] args){
        // String s="lee(t(c)o)de)";
        // System.out.println(minrem(s));     // INPUT : lee(t(c)o)de)    OUTPUT : lee(t(c)o)de

        // MINIMUM swaps req to make the String balanced

        String s="][][";
        System.out.println(minswaps(s));    // INPUT : "]]][[["  OUTPUT : 2 // ip: ][][  OP: 1

    }
    public static int minswaps(String s){
        int n=s.length();
        int bal=0;
        int maximbal=0;

        for(char ch:s.toCharArray()){
            if(ch=='['){
                bal++;
            }
            else{
                bal--;
            }
            if(bal<maximbal){
                maximbal=bal;
            }
            System.out.println(maximbal);
        }
        return (-maximbal+1)/2;

    }

    public static String minrem(String s){

        int n=s.length();
        StringBuilder res=new StringBuilder(s);
        int op=0,clo=0;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='('){
                op++;
            }else if(ch==')'){
                if(op==0){
                    res.setCharAt(i, '.');
                }else{
                    op--;
                }
            }
            System.out.println(res);
        }
        for(int i=n-1;i>=0;i--){
            char ch=s.charAt(i);
            if(ch==')'){
                clo++;
            }else if(ch=='('){
                if(clo==0){
                    res.setCharAt(i, '.');
                }else{
                    clo--;
                }
            }
        }
        String r="";
        for(char ch: res.toString().toCharArray()){
            if(ch!='.'){
                r+=ch;
            }
        }
        return r;
    }
}
