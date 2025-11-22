// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Capgemini_coding_q {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        String s="ZOHOCORPORATION";
        System.out.println(s.indexOf('O'));
        // String s="Hello##wor#ld";
        // StringBuilder k=new StringBuilder();
        // String r="";
        // for(int i=0;i<s.length();i++){
        //     if(s.charAt(i)=='#'){
        //         r=s.charAt(i)+r;
        //     }
        //     else{
        //         r+=s.charAt(i);
        //     }
        // }
        // System.out.println(r);
        // output: ###Helloworld


        
        // String s="aaabaccddeg";
        // int[] count=new int[26];
        // for(int i=0;i<s.length();i++){
        //     count[s.charAt(i)-'a']++;
        // }
        // for(int i=0;i<26;i++){
        //     if(count[i]!=0){
        //     System.out.print((char)(i+'a'));
        //     System.out.print(count[i]);
                
        //     }
        // }
        // output: a4b1c2d2e1g1
        



        //  Snake pattern
        // int[][] a={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16},{17,18,19,20}};
        // for(int i=0;i<5;i++){
        //     if(i%2==0){
        //         for(int j=0;j<4;j++){
        //             System.out.print(a[i][j]+" ");
        //         }
        //     }
        //     else{
        //         for(int j=3;j>=0;j--){
        //             System.out.print(a[i][j]+" ");
        //         }
        //     }
        // }
        // output: 1 2 3 4 8 7 6 5 9 10 11 12 16 15 14 13 17 18 19 20
        




        //  SPIRAL PATTERN
        // int[][] a={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16},{17,18,19,20}};
        // int r=a.length;
        // int c=a[0].length;
        
        // int top=0,bot=r-1;
        // int left=0,right=c-1;
        
        // while(top<=bot && left<=right){
        //     for(int i=left;i<=right;i++){
        //         System.out.print(a[top][i]+" ");
        //     }
        //     top++;
        //     for(int i=top;i<=bot;i++){
        //         System.out.print(a[i][right]+" ");
        //     }
        //     right--;
        //     if(top<=bot){
        //         for(int i=right;i>=left;i--){
        //             System.out.print(a[bot][i]+" ");
        //         }
        //         bot--;
        //     }
        //     if(left<=right){
        //         for(int i=bot;i>=top;i--){
        //             System.out.print(a[i][left]+" ");
        //         }
        //         left++;
        //     }
        // }
        
        // output: 1 2 3 4 8 12 16 20 19 18 17 13 9 5 6 7 11 15 14 10
        



        // OCCURANCE OF THE ELEMENTS IN AN ARRAY
        // int a[]={1,2,3,3,4,1,4,5,1,2};
        // boolean vis[]=new boolean[a.length];
        // for(int i=0;i<a.length-1;i++){
        //     if(vis[i]==false){
        //         int c=1;
        //         vis[i]=true;
        //         for(int j=i+1;j<a.length;j++){
        //             if(a[i]==a[j]){
        //                 c++;
        //                 vis[j]=true;
        //             }
        //         }
        //         System.out.println(a[i]+" occurs "+c+" times.");
        //     }
        // }
        // OUTPUT: 1 occurs 3 times.
        // 2 occurs 2 times.
        // 3 occurs 2 times.
        // 4 occurs 2 times.
        // 5 occurs 1 times.
        


        // CAR DEALERSHIP
        // int a[]={4,2,4,0,1,2};
        // for(int i=0;i<a.length;i+=2){
        //     int sum=a[i]*4 + a[i+1]*2;
        //     System.out.println("DEALER "+(i+2)/2+" HAS "+sum+" TYRES");
        // }
        // OUTPUT : DEALER 1 HAS 20 TYRES
        // DEALER 2 HAS 16 TYRES
        // DEALER 3 HAS 8 TYRES
        
    }
}