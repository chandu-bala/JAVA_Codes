import java.util.*;
public class MyClass2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Player player[]=new Player[4];

        for(int i=0;i<4;i++){
            int a=sc.nextInt();sc.nextLine();
            String b=sc.nextLine();
            String c=sc.nextLine();
            int d=sc.nextInt();
            sc.nextLine();

            player[i]=new Player(a, b, c, d);
        }

        String skill=sc.nextLine();
        String level=sc.nextLine();
        int total=findPointsForGivenSkill(player,skill);
        if(total>0){
            System.out.println(total);
        }else{
            System.out.println("The given Skill is not available");
        }

        Player[] resPlayers=getPlayerBasedOnLevel(skill,level,player);
        int totalpoints=0;
        if(resPlayers!=null){
            for(int i=0;i<resPlayers.length;i++){
                // totalpoints+=resPlayers[i].getPoints();
                System.out.println(resPlayers[i].getId());
            }
        }else{
            System.out.println("No player is available with specified level, skill and eligibility points");
        }

    }
    public static Player[] getPlayerBasedOnLevel(String skill,String level,Player[] player){
        Player[] matchedplayers=new Player[0];
        
        for(int i=0;i<player.length;i++){
            if(player[i].getLevel().equalsIgnoreCase(level) && player[i].getSkill().equalsIgnoreCase(skill) && player[i].getPoints()>=20){
                matchedplayers=Arrays.copyOf(matchedplayers,matchedplayers.length+1);
                matchedplayers[matchedplayers.length-1]=player[i];
            }
        }
        if(matchedplayers.length>0){
            return matchedplayers;
        }else{
            return null;
        }
    }
    public static int findPointsForGivenSkill(Player[] player,String skill){
        int total=0;

        for(Player p:player){
            if(p.getSkill().equalsIgnoreCase(skill)){
                total+=p.getPoints();
            }
        }
        return total;
    }

    
}
class Player{
    private int Id;
    private String skill;
    private String level;
    private int points;

    Player(int id,String name, String level,int points){
        this.Id=id;
        this.skill=name;
        this.level=level;
        this.points=points;
    }
    public int getId(){
        return this.Id;
    }
    public String getSkill(){
        return this.skill;
    }
    public String getLevel(){
        return this.level;
    }
    public int getPoints(){
        return this.points;
    }
}
