import java.util.*;
class FootWear{
    private int footwearId;
    private String footwearName;
    private String footwearType;
    private int price;

    public FootWear(int id,String name, String type, int price){
        this.footwearId=id;
        this.footwearName=name;
        this.footwearType=type;
        this.price=price;
    }
    public int getId(){
        return footwearId;
    }
    public String getName(){
        return footwearName;
    }
    public String getType(){
        return footwearType;
    }
    public int getPrice(){
        return price;
    }
}
public class footwearProgrammm {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        FootWear[] footwear=new FootWear[5];
        for(int i=0;i<5;i++){
            int id=sc.nextInt();
            sc.nextLine();
            String Name=sc.nextLine();
            String Type=sc.nextLine();
            int price=sc.nextInt();
            sc.nextLine();
            footwear[i]=new FootWear(id, Name, Type, price);
        }

        String fType=sc.nextLine();

        int count=getCountByType(footwear,fType);
        if(count==0){
            System.out.println("Footwear not available");
        }else{
            System.out.println(count);
        }


        String inputFootwearName=sc.nextLine();
        FootWear secondHighest=getSecondHighestPriceByBrand(footwear,inputFootwearName);

        if(secondHighest!=null){
            System.out.println(secondHighest.getId());
            System.out.println(secondHighest.getName());
            System.out.println(secondHighest.getType());
            System.out.println(secondHighest.getPrice());
        }else{
            System.out.println("Brand not available");
        }
        sc.close();
    }
    public static FootWear getSecondHighestPriceByBrand(FootWear[] footwear,String fName){
        List<FootWear> matching=new ArrayList<>();

        for(FootWear curr:footwear){
            if(curr.getName().equalsIgnoreCase(fName)){
                matching.add(curr);
            }
        }
        if(matching.size()<2){
            return null;
        }
        matching.sort((a,b)-> b.getPrice()-a.getPrice());
        return matching.get(1);

    }

    public static int getCountByType(FootWear[] footwear,String fType){
        int c=0;

        for(FootWear curr:footwear){
            if(curr.getType().equalsIgnoreCase(fType)){
                c++;
            }
        }
        return c;
    }
    
}
