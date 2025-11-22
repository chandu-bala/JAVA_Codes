import java.util.Scanner;
import java.util.Stack;

public class Hello {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      String str=sc.nextLine();
      Stack<Character> s=new Stack<>();
      for (int i=0; i<str.length();i++)
      {
        char ch = str.charAt(i);
        if(ch=='(')
        {
          s.push(ch);
        }
        else if(ch==')')
        {
          s.pop();
        }
        else {
          System.out.println("invalid");
          break;
        }

           }
           if(!s.isEmpty())
           {
            System.out.println("Not");
           }
           else{
            System.out.println("balanced");
           }
      // Stack<Integer> s=new Stack<>();
      // for(int i=0;i<str.length();i++)
      // {
      //   char ch=str.charAt(i);
      //   if(ch>='0'&&ch<='9')
      //   {
      //     s.push(ch-'0');
      //   }
      //   else{
      //     int a=s.pop();
      //     int b=s.pop();
      //     int res=0;
      //     switch(ch){
      //       case '+':
      //         res=b+a;
      //         break;
      //       case '-':
      //         res=b-a;
      //         break;
      //       case '*':
      //         res=b*a;
      //         break;
      //       case '/':
      //         res=b/a;
      //         break;
      //       case '^':
      //         res=b^a;
      //         break;
      //       default:
      //         System.out.println("Invalid");
      //         break;
      //     }
      //     s.push(res);
      //   }
        
      // }
      // System.out.println(s.pop());
      // String []w=s.split(" ");
      // String res ="";
      // int c=0;
      // for(int i=0;i<w.length;i++)
      // {
      //   if(w[i].length()>c)
      //   {
      //     c=w[i].length();
      //     res=w[i];
      //   }
      // }
      // System.out.println(res.toString());
      // String s2=sc.nextLine();
      // int count[]=new int[26];
      // int c=0;
      // for(int i=0;i<s1.length();i++)
      // {
      //   count[s1.charAt(i)-'a']++;
      // }
      // for(int j=0;j<s2.length();j++)
      // {
      //   count[s2.charAt(j)-'a']--;
      // }
      // for(int i=0;i<26;i++)
      // {
      //   if(count[i]!=0)
      //   {
      //     c=c+Math.abs(count[i]);
      //   }
      // }
      // System.out.println(c/2);

    }
  }