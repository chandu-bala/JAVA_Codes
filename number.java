import java.util.*;
public class number {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=456;
        int[] a=parts(num);
        System.out.println(Arrays.toString(a));
    }
    static int[] parts(int num){
        // int[] res=new int[Integer.toString(num).length()];
        List<Integer> res=new ArrayList<>();
        int k=0;
        while(num!=0){
            int rem=num%10;
            res.add(rem*(int)Math.pow(10,k));
            k++;
            num/=10;
        }
        int a[]=new int[res.size()];
        for(int i=0;i<res.size();i++){
            a[i]=res.get(i);
        }
        return a;
    }
}

