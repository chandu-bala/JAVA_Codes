class INE extends Exception{
    public INE(String msg){
        super(msg);
    }
}
class IME extends Exception{
    public IME(String msg){
        super(msg);
    }
}
class student{
    private int marks;
    private String name;
    public void setname(String name) throws INE{
        if(name==null || name.isEmpty()){
            throw new INE("Name is empty");
        }
        this.name=name;
    }
    public void setmarks(int n) throws IME{
        if(n<0 || n>100){
            throw new IME("Enter in between 0 and 100");
        }
        this.marks=n;
    }
    public void display(){
        System.out.println("NAME : "+name+" Marks : "+marks);
    }
}
class excep{
    public static void main(String[] args) {
        student s=new student();
        try{
            s.setname("");
            s.display();
        }
        catch(INE e){
            System.out.println("INVALID NAME EXCEPTION"+e.getMessage());
        }
        try{
            s.setmarks(-1);
            s.display();
        }
        catch(IME e){
            System.out.println("INVALID MARKS EXCEPTION"+e.getMessage());
        }
        finally{
            System.out.println("Program execution completed");
        }
       
    }
}