import java.util.*;
public class absdiff {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int num=sc.nextInt();
        int diff=sc.nextInt();
        System.out.println(findcount(a,n,num,diff));
    //         Example Input
    // Copy
    // Edit
    // 5
    // 1 5 7 9 10
    // 8
    // 2
    // 🔄 What Happens
    // We want to find how many numbers in the array are within ±2 of 8.

    // |8 - 1| = 7 ❌

    // |8 - 5| = 3 ❌

    // |8 - 7| = 1 ✅

    // |8 - 9| = 1 ✅

    // |8 - 10| = 2 ✅

    // So, 3 elements meet the condition. Output: 3
    }
    static int findcount(int[] a,int n,int num,int diff){
        int count=0;
        for(int i=0;i<n;i++){
            int k=num-a[i];
            int res=Math.abs(k);
            if(res<=diff){
                count++;
            }
        }
        if(count==0){
            return -1;
        }
        else{
            return count;
        }
    }
}
