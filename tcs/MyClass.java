import java.util.*;
public class MyClass {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Employee employee[]=new Employee[4];

        for(int i=0;i<4;i++){
            int a=sc.nextInt();
            sc.nextLine();
            String b=sc.nextLine();
            String c=sc.nextLine();
            double d=sc.nextDouble();
            sc.nextLine();
            boolean e=sc.nextBoolean();sc.nextLine();

            employee[i]=new Employee(a,b,c,d,e);

        }
        String ip_branch=sc.nextLine();
        int count=findCountOfEmployeesUsingCompTransport(employee,ip_branch);
        if(count>0){
            System.out.println(count);
        }else{
            System.out.println("No such Employees");
        }


        Employee[] secemp=findEmployeeWithSecondHighestRating(employee);
        if(secemp!=null){
            for(int i=0;i<secemp.length;i++){
                System.out.println(secemp[i].getRating());
            }
        }

    }
    public static Employee[] findEmployeeWithSecondHighestRating(Employee[] emp){
        Employee[] sec=new Employee[0];
        Employee temp;

        for(int i=0;i<emp.length;i++){
            if(emp[i].getComTransport()==false){
                sec=Arrays.copyOf(sec,sec.length+1);
                sec[sec.length-1]=emp[i];
            }
        }

        for(int i=0;i<sec.length;i++){
            for(int j=i;j<sec.length;j++){
                if(sec[i].getRating()<sec[j].getRating()){
                    temp=sec[i];
                    sec[i]=sec[j];
                    sec[j]=temp;
                }
            }
        }
        if(sec.length>0){
            return sec;
        }else{
            return null;
        }
    }
    public static int findCountOfEmployeesUsingCompTransport(Employee[] employee,String br){
        int c=0;
        for(Employee emp:employee){
            if(emp.getBranch().equalsIgnoreCase(br) && emp.getComTransport()==true){
                c++;
            }
        }
        return c;
    }
    
}

class Employee{
    private int employeeId;
    private String name;
    private String branch;
    private double rating;
    private boolean Com_transport;

    Employee(int empid,String name,String branch,double rating,boolean t){
        this.employeeId=empid;
        this.name=name;
        this.branch=branch;
        this.rating=rating;
        this.Com_transport=t;
    }

    public String getBranch(){
        return this.branch;
    }
    public boolean getComTransport(){
        return this.Com_transport;
    }
    public double getRating(){
        return this.rating;
    }
}