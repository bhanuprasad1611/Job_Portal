public class job {
    //this is to store the job details given by jobprovider . this can be added from jobprovider block
    private int id;
    private String role;
    private int salary;
    private String skills;
    private String company;
    private int year;
    public job(int id,String role,int salary,String skills,String comapny,int year){
        this.id=id;
        this.role=role;
        this.salary=salary;
        this.skills=skills;
        this.company=comapny;
        this.year=year;

    }
// to see the  requirments give for the job by provider
    public void viewjob(){
        System.out.println("job id is "+this.id);
        System.out.println("role is  "+this.role);
        System.out.println("salary is "+this.salary);
        System.out.println("skills is  "+this.skills);
        System.out.println("company name is  "+this.company);
        System.out.println("year is "+this.year);
    }
    //  this is  to give the year by  applicants to  check the jobs in the year
    public int getYear(){
        return year;
    }
}
