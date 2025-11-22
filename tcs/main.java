class main{
    public static void main(String[] args) {
        String s="Everyone should practise and learn to became professional";

        String[] words=s.split(" ");
        int c=0;
        for(String word:words){
            
            char ch=Character.toLowerCase(word.charAt(0));
            if(isvowel(ch)){
                c++;
            }
        }

        if(c==0){
            System.out.println("no String found");
        }else{
            System.out.println(c);
        }
    }
    public static boolean isvowel(char ch){
        return ch=='a' || ch=='e' || ch=='i' ||ch=='o'|| ch=='u';
    }
}