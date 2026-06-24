public class Applicationdetails {
    // to enter the details about you to get the job
    private String name;
    private long phno;
    private String email;
    private int passedout;
    private double  cgpa;
    private int jobid;
    public Applicationdetails(String name,long phno,String email,int passedout,double  cgpa,int jobid ){
        this.name=name;
        this.phno=phno;
        this.email=email;
        this.passedout=passedout;
        this.cgpa=cgpa;
        this.jobid=jobid;

    }
    // to see the applicantions details  give by the applicant details
    public void viewapplicants(){
        System.out.println("name is"+this.name);
        System.out.println("phone number is"+this.phno);
        System.out.println("email:"+this.email);
        System.out.println("year of passed"+this.passedout);
        System.out.println("cgpa is"+this.cgpa);
        System.out.println("job id is"+this.jobid);

    }

    
}
