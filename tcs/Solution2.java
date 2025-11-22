
import java.util.*;
public class Solution2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Course[] course=new Course[4];

        for (int i =0; i < 4; i++) {
            int id=sc.nextInt();
            sc.nextLine();
            String name=sc.nextLine();
            String admin=sc.nextLine();
            int quiz=sc.nextInt();
            int handson=sc.nextInt();
            sc.nextLine();
            course[i]=new Course(id,name,admin,quiz,handson);
        }
        String ip_course=sc.nextLine();
        int hand=sc.nextInt();
        int avg_quiz= findAvgOfQuizByAdmin(course,ip_course);

        if(avg_quiz!=0){
            System.out.println("average of quiz for "+ip_course+" is "+avg_quiz);
        }else{
            System.out.println("No course found");
        }

        Course[] ans2=sortCoursesByHandson(course,hand);

        if(ans2!=null){
            for(int i=0;i<ans2.length;i++){
                System.out.println(ans2[i].getName());
            }
        }else{
            System.out.println("no course found with mentioned attribute");
        }


    }
    public static Course[] sortCoursesByHandson(Course[] course, int hand){
        List<Course> match=new ArrayList<>();

        for(Course curr: course){
            if(curr.getHandsOn()<hand){
                match.add(curr);
            }
        }
        match.sort((a,b) -> a.getHandsOn()-b.getHandsOn());
        return match.toArray(new Course[0]);

    }
    public static Course[] sortCourseByHandson(Course[] course,int hand){
        Course[] res=new Course[0];

        for(int i=0;i<course.length;i++){
            if(course[i].getHandsOn()<hand){
                res=Arrays.copyOf(res,res.length+1);
                res[res.length-1]=course[i];
            }
        }

        Course val;

        for(int i=0;i<res.length;i++){
            for(int j=i+1;j<res.length;j++){
                if(res[i].getHandsOn()>res[j].getHandsOn()){
                    val=res[i];
                    res[i]=res[j];
                    res[j]=val;
                }
            }
        }
        if(res.length>0){
            return res;
        }else{
            return null;
        }


    }
    public static int findAvgOfQuizByAdmin(Course[] course,String admin){
        int res=0,c=0,sum=0;

        for(Course curr:course){
            if(curr.getAdmin().equalsIgnoreCase(admin)){
                sum+=curr.getQuiz();
                c++;
            }
        }
        if(c>0){
            res=sum/c;
        }else{
            return res;
        }
        return res;
    }
}
class Course{
    private int courseId;
    private String courseName;
    private String courseAdmin;
    private int quiz;
    private int handson;

    Course(int id,String name,String admin,int quiz,int handson){
        this.courseId=id;
        this.courseName=name;
        this.courseAdmin=admin;
        this.quiz=quiz;
        this.handson=handson;
    }

    public String getAdmin(){
        return courseAdmin;
    }
    public int getQuiz(){
        return quiz;
    }
    public String getName(){
        return courseName;
    }
    public int getHandsOn(){
        return handson;
    }
}
