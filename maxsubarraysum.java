public class maxsubarraysum {
    public static void main(String[] args) {
        int n=9;
        int arr[]={2, 3, -8, 7, -1, 2, 3};
        System.out.println(maxsum(arr));// op: 7,-1,2,3;  sum=11

    }
    static int maxsum(int[] a){
        int m=a[0];
        int cs=a[0];
        for(int i=1;i<a.length;i++){
            cs=Math.max(a[i],cs+a[i]);
            m=Math.max(m,cs);
        }
        return m;
    }
}
