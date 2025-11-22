import java.util.*;
class Player {
    private int id;
    private String country;
    private String side;
    private double price;

    Player(int id,String country,String side,double price){
        this.id=id;
        this.country=country;
        this.side=side;
        this.price=price;
    }
    public String getSide(){
        return side;
    }
    public int getId()
    {
        return id;
    }    
}
public class PlayerProgram{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Player[] players=new Player[4];

        for(int i=0;i<4;i++){
            int a=sc.nextInt();sc.nextLine();
            String b=sc.nextLine();
            String c=sc.nextLine();
            double d=sc.nextDouble();sc.nextLine();
            players[i]=new Player(a,b,c,d);
        }

        String str=sc.nextLine();

        Player[] PlayerMatch=searchforPlayerMatch(players,str);

        if(PlayerMatch.length==0){
            System.out.println("No such players");

        }else{
            for(Player curr: PlayerMatch){
                System.out.println(curr.getId());
            }
        }
    }
    public static Player[] searchforPlayerMatch(Player[] players, String str){
        List<Player> match=new ArrayList<>();

        for(Player curr: players){
            if(curr.getSide().equalsIgnoreCase(str)){
                match.add(curr);
            }
        }
        match.sort((a,b) -> a.getId()-b.getId());

        
        return match.toArray(new Player[0]);

    }
}
