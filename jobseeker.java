import java.util.ArrayList;
import java.util.Scanner;

public class jobseeker {// here the applicant eapply for the job by giving his information
    public void addforjob(ArrayList<Applicationdetails> applications,Scanner sc){
       sc.nextLine();
        System.out.println("enter the name");
        String name=sc.nextLine();
        System.out.println("enter the phoneno:");
        long  phno=sc.nextLong();
        sc.nextLine();
        System.out.println("enter  the email");
        String email=sc.nextLine();
        System.out.println("enter the year of passedout year");
        int passedout=sc.nextInt();
        System.out.println("enter the cgpa");
        int  cgpa=sc.nextInt();
        System.out.println("enter the jobid");
        int jobid=sc.nextInt();
        Applicationdetails newaApplicationdetails=new Applicationdetails(name, phno, email, passedout, cgpa, jobid);
        applications.add(newaApplicationdetails);//  here we add the applications intoo the arraylist
        System.out.println("job applied successfully");

    }
    ///  here we check the jobs by year
    public void fliterByYear(ArrayList<job> jobs,Scanner sc){
        System.out.println("enter the year:");
        int year=sc.nextInt();
        boolean found=false;
        for(job j:jobs){
            if(year==j.getYear()){
                j.viewjob();
                found=true;
            }
        }
        if(found==false){
            System.out.println("No jobs found...");
        }

    }
}
