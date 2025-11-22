import java.util.*;

class Fruits{
    private int fruitId;
    private String fruitName;
    private int price;
    private int rating;

    public Fruits(int id,String name,int price,int rating){
        this.fruitId=id;
        this.fruitName=name;
        this.price=price;
        this.rating=rating;
    }
    public int getId(){
        return fruitId;

    }
    public String getName(){
        return fruitName;
    }
    public int getPrice(){
        return price;
    }
    public int getRating(){
        return rating;
    }
}
public class FruitsProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Fruits[] fruits=new Fruits[4];

        for(int i=0;i<4;i++){
            int id=sc.nextInt();sc.nextLine();
            String name=sc.nextLine();
            int price=sc.nextInt();
            sc.nextLine();
            int rating=sc.nextInt();sc.nextLine();

            fruits[i]=new Fruits(id, name, price, rating);
        }
        int threshold=sc.nextInt();

        Fruits maxpricedFruit=findMaximumPriceByRating(fruits,threshold);

        if(maxpricedFruit!=null){
            System.out.println(maxpricedFruit.getId());
        }else{
            System.out.println("No such Fruit");
        }
    }

    public static Fruits findMaximumPriceByRating(Fruits[] fruits,int th){
        List<Fruits> match=new ArrayList<>();

        for(Fruits curr:fruits){
            if(curr.getRating()>th){
                match.add(curr);
            }
        }
        match.sort((a,b)-> b.getPrice()-a.getPrice());

        if(match.size()==0){
            return null;
        }
        return match.get(0);
    }
}
