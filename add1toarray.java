public class add1toarray {
    public static void main(String[] args) {
        int arr[]={9,9,9};  // OUTPUT: 1 0 0 0     //plus one.
        int[] res=result(arr);
        for(int r : res){
            System.out.print(r+" ");
        }
    }


    
    static int[] result(int[] arr){
        int n=arr.length-1;
        int c=0;
        for(int i=n;i>=0;i--){
            if(arr[i]<9){
                arr[i]=arr[i]+1;
                return arr;
            }else{
                arr[i]=0;
            }
        }
        int r[]=new int[n+2];
        r[0]=1;
        return r;
    }
}
