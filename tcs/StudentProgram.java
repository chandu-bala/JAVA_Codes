import java.util.*;
class Student{
    private int rollNo;
    private String name;
    private String branch;
    private double score;
    private boolean dayScholar;

    public Student(int roolno,String name,String branch,double score,boolean dayscholar){
        this.rollNo=roolno;
        this.name=name;
        this.branch=branch;
        this.score=score;
        this.dayScholar=dayscholar;
    }
    public int getRollNo(){
        return rollNo;
    }
    public String getName(){
        return name;
    }
    public String getBranch(){
        return branch;
    }
    public double getScore(){
        return score;
    }
    public boolean getDayScholar(){
        return dayScholar;
    }
}
public class StudentProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Student[] students=new Student[4];
        for(int i=0;i<4;i++){
            int a=sc.nextInt();sc.nextLine();
            String b=sc.nextLine();
            String c=sc.nextLine();
            double d=sc.nextDouble();sc.nextLine();
            boolean e=sc.nextBoolean();sc.nextLine();

            students[i]=new Student(a,b,c,d,e);
        }

        int count=findCountOfDayscholarStudents(students);
        if(count==0){
            System.out.println("There are no such dayscholar students");
        }else{
            System.out.println(count);
        }
        Student secHighest=findStudentwithSecondHighestScore(students);
        if(secHighest!=null){
            System.out.println(secHighest.getRollNo()+"#"+secHighest.getName()+"#"+secHighest.getScore());
        }else{
            System.out.println("There are no student from non day scholar");
        }
    }

    public static int findCountOfDayscholarStudents(Student[] students){
        int c=0;

        for(Student curr:students){
            if(curr.getScore()>80 && curr.getDayScholar()==true){
                c++;
            }
        }
        return c;
    }
    public static Student findStudentwithSecondHighestScore(Student[] students){
        List<Student> match=new ArrayList<>();

        for(Student curr:students){
            if(curr.getDayScholar()==false){
                match.add(curr);
            }
        }
        if(match.size()<2){
            return null;
        }
        match.sort((a,b)-> (int)b.getScore()-(int)a.getScore());
        // match.sort((a,b)-> Double.compare(b.getScore()-a.getScore()));
        return match.get(1);
    }
}
