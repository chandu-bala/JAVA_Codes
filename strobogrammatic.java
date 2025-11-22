import java.util.*;
public class strobogrammatic {
    static boolean strobo(String s)
    {
        int n=s.length();
        int start=0;
        int end=n-1;
        if(start<end)
        {
            if(s.charAt(start)=='6'&&s.charAt(end)=='9')
            {
                start++;
                end--;
                return true;
                
            }
            if(s.charAt(start)=='9'&&s.charAt(end)=='6')
            {
                start++;
                end--;
                return true;
                
            }
            if(s.charAt(start)=='8'&&s.charAt(end)=='8'||s.charAt(start)=='1'&&s.charAt(end)=='1'||s.charAt(start)=='0'&&s.charAt(end)=='0')
            {
                start++;
                end--;
                return true;
                
            }
        }
        // for(int i=0;i<n;i++)
        // {
        //     char ch=s.charAt(i);
        //     if(ch=='1')
        //     {
        //         if(s.charAt((n-i)%n)=='1')
        //         {
        //             return true;
        //         }
        //     }
        //     else if(ch=='8')
        //     {
        //         if(s.charAt((n-i)%n)=='8')
        //         {
        //             return true;
        //         }
        //     }
        //     else if(ch=='0')
        //     {
        //         if(s.charAt((n-i)%n)=='0')
        //         {
        //             return true;
        //         }
        //     }
        //     if(ch=='6')
        //     {
        //         if(s.charAt((n-i)/n)=='9'&&s.charAt(((n-1)/2)+1)!='6')
        //         {
        //             return true;
        //         }
        //     }
        //     if(ch=='9')
        //     {
        //         if(s.charAt((n-i)/n)=='6'&&s.charAt(((n-1)/2)+1)!='9')
        //         {
        //             return true;
        //         }
        //     }

        // }
        
        return false;
    }
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        strobogrammatic k=new strobogrammatic();
        System.out.println(k.strobo(s));

    }
}
