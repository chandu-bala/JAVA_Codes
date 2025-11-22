import java.util.*;
class Student {
    private int rollNo;
    private String name;
    private String subject;
    private char grade;
    private String date;

    Student(int r,String n,String s,char g,String d){
        this.rollNo=r;
        this.name=n;
        this.subject=s;
        this.grade=g;
        this.date=d;
    }

    public char getGrade(){
        return grade;
    }
    public String getDate(){
        return date;
    }
    public int getRollNo(){
        return rollNo;
    }
    public String getName(){
        return name;
    }
    public String getSubject(){
        return subject;
    }

}
public class StudentProgram2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Student[] students=new Student[4];

        for(int i=0;i<4;i++){
            int a=sc.nextInt();sc.nextLine();
            String b=sc.nextLine();
            String c=sc.nextLine();
            char d=sc.nextLine().charAt(0);
            String e=sc.nextLine();

            students[i]=new Student(a, b, c, d, e);
        }

        char grade=sc.nextLine().charAt(0);
        int mon=sc.nextInt();

        Student[] studentsFound=findStudentByGradeAndMonth(students,grade,mon);
        if(studentsFound.length==0){
            System.out.println("No Student Found");
        }else{
            for(Student curr: students){
                System.out.println(curr.getName() + " "+ curr.getSubject());
            }
            System.out.println(studentsFound.length);
        }
    }
    public static Student[] findStudentByGradeAndMonth(Student[] students, char grade, int mon){
        List<Student> match=new ArrayList<>();

        for(Student curr: students){
            if(curr.getGrade()==grade && Integer.parseInt(curr.getDate().substring(3,5))==mon){
                match.add(curr);
            }
        }
        match.sort((a,b) -> a.getRollNo()-b.getRollNo());
        return match.toArray(new Student[0]);
    }

}
