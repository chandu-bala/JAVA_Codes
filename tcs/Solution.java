
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Resort[] resorts=new Resort[4];

        for(int i=0;i<4;i++){
            int id=sc.nextInt();
            sc.nextLine();
            String name=sc.nextLine();
            String cat=sc.nextLine();
            double price=sc.nextDouble();
            double rat=sc.nextDouble();
            sc.nextLine();
            resorts[i]=new Resort(id, name, cat, price, rat);
        }

        String ip_cat=sc.nextLine();

        int avg_price=findAvgPrice(resorts,ip_cat);

        if(avg_price>0){
            System.out.println("Average price of "+ip_cat+"is "+avg_price);
        }else{
            System.out.println("there is no such avaliabke resort");
        }


    }
    public static int findAvgPrice(Resort[] resorts,String ip_cat){
        int avgamount=0,avgprice=0,count=0;

        for(Resort resort:resorts){

            if(resort.getCategory().equalsIgnoreCase(ip_cat) && resort.getRating()>4){
                avgprice+=resort.getPrice();
                count++;
            }
        }
        if(count>0){
            avgamount=avgprice/count;
        }else{
            return avgamount;
        }
        return avgamount;

    }
}


class Resort{
    private int ResortId;
    private String resortName;
    private String category;
    private double price;
    private double rating;

    Resort(int id, String name,String cat,double price,double rat){
        this.ResortId=id;
        this.resortName=name;
        this.category=cat;
        this.price=price;
        this.rating=rat;
    }

    public String getCategory(){
        return category;
    }
    public double getPrice(){
        return price;
    }
    public double getRating(){
        return rating;
    }

}