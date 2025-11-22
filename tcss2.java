import java.util.*;
public class tcss2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        String s3=sc.nextLine();
        for(int i=0;i<s1.length();i++){
            char c=s1.charAt(i);
            if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
                System.out.print('%');
            }
            else{
                System.out.print(c);
            }
        }
        for(int i=0;i<s2.length();i++){
            char c=s2.charAt(i);
            if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
                System.out.print(c);
            }
            else{
                System.out.print('#');
            }
        }
        System.out.print(s3.toUpperCase());
        // int num=sc.nextInt();
        // int odd=1,e=1;
        // for(int n=1;n<=num;n++){

        //     if(n%2==0){
        //         System.out.print(odd+" ");
        //         odd*=3;
        //     }
        //     else{
        //         System.out.print(e+" ");
        //         e*=2;
        //     }
        // } INPUT: 16         output: 1 1 2 3 4 9 8 27 16 81 32 243 64 729 128 2187
            // int a=0,b=0;
        // for(int i=1;i<=n;i++){
        //     if(i%2!=0){
        //         System.out.print(a+" ");
        //         a+=7;
        //     }
        //     else{
        //         System.out.print(b+" ");
        //         b+=6;
        //     }
        // }Input: 15            output: 0 0 7 6 14 12 21 18 28 24 35 30 42 36 49
        
        // check(num);    to return weather it is prime or not.
        // if((l%4==0 && l%100!=0) || (l%400==0)){
        //     System.out.println(l+" is A Leap Year");
        // }
        // else{
        //     System.out.println(l+" is Not a Leap Year");
        // }
        // int max=20;
        // ArrayList<Integer> a=new ArrayList<>();
        // while(sc.hasNextLine()){
        //     String num=sc.nextLine();
        //     if(num.isEmpty()){
        //         break;
        //     }
        //     int number=Integer.parseInt(num);
        //     if(number<=0 || number>=120){
        //         System.out.println("Invalid Input");
        //         break;
        //     }
        //     a.add(number);
        //     if(a.size()>max){
        //         System.out.println("Invalid Input");
        //         return;
        //     }
        // }
        // findcost(a);
    }
    static void check(int n){
        if(n<0){
            System.out.println("Enter a Positive number");
        }
        else{
            if(prime(n)){
                System.out.println("It is a prime number");
            }
            else{
                System.out.println("It is not a prime number");
            }
        }
    }
    static boolean prime(int n){
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    static void findcost(ArrayList<Integer> a){
        int fees=0;
        for(int age : a){
            if(age<17){
                fees+=200;
            }
            else if(age>=17 && age<=40){
                fees+=400;
            }
            else{
                fees+=300;
            }
        }
        System.out.println(fees);
    }
}
