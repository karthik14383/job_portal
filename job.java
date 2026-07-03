public class job{
    private int id;
    private String role;
    private String skill;
    private int salary;
    private String company;
    private int year;
    public job(int id,String role,int salary,String skill,String company,int year){
        this.id=id;
        this.role=role;
        this.salary=salary;
        this.skill=skill;
        this.company=company;
        this.year=year;
    }
    public void viewjob(){
        System.out.println("job id is "+this.id);
        System.out.println("job role is "+this.role);
        System.out.println("job salary is "+this.salary);
        System.out.println("skill required is "+this.skill);
        System.out.println("company name is "+this.company);
        System.out.println("year is "+this.year);
    }
    public int getYear() {
        return year;
    }
     public int getId() {
        return id;
    }
    
    
}