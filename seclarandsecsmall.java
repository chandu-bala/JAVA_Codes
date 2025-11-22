import java.util.*;
public class seclarandsecsmall {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println(largesmallsum(n,a));
    }
    static int largesmallsum(int n,int[] a){
        ArrayList<Integer> a1=new ArrayList<>();
        ArrayList<Integer> a2=new ArrayList<>();
        if(n==0 || n<=3){
            return 0;
        }
        for(int i=0;i<n;i++){
            if(i%2==0){
                a1.add(a[i]);
            }
            else{
                a2.add(a[i]);
            }
        }
        Collections.sort(a1);
        Collections.sort(a2);
        return a1.get(a1.size()-2)+a2.get(1);

    }
}
