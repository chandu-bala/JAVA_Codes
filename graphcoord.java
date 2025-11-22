public class graphcoord {
    public static void main(String[] args) {
        int a=3;
        dist(a);
    }
    public static void dist(int a){
        int dist=0;
        int x=0;
        int y=0;
        char ch='R';
        while(a>0){
            switch(ch){
                case 'R':
                    x+=dist;
                    dist+=10;
                    ch='U';
                    break;
                case 'U':
                    y+=dist;
                    dist+=10;
                    ch='L';
                    break;
                case 'L':
                    x-=dist;
                    dist+=10;
                    ch='D';
                    break;
                case 'D':
                    y-=dist;
                    dist+=10;
                    ch='R';
                    break;
            }
            a--;
        }
        System.out.println(x+" "+y +" "+dist);
    }
}
