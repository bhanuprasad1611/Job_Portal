
import java.util.ArrayList;
import java.util.Scanner;

public class jobprovider {
    public void addjob(ArrayList<job> jobs,Scanner sc){// to give user input from the provider to about job 
        System.out.println("enter  the id");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("enter the job role");
        String  role=sc.nextLine();
        System.out.println("enter  the salaryin lpa");
        int salary=sc.nextInt();
        sc.nextLine();
        System.out.println("enter the job skills");
        String skill=sc.nextLine();
        System.out.println("enter the company");
        String company=sc.nextLine();
        System.out.println("enter the year");
        int year=sc.nextInt();
        jobs.add(new job(id, role, salary, skill, company,year));
        System.out.println("job added successfully");


    }
    // to  view the jobs in the arraylist provided by the jobprovider
    public void viewJobs(ArrayList<job> jobs){
        if(jobs.isEmpty()){
            System.out.println("no jobs");
        }
        for(job j:jobs){
            j.viewjob();
        }
    }
    // to view the applications details by the applicants stored in the arraylist
    public void view(ArrayList<Applicationdetails> applications){

        if(applications.isEmpty()){
            System.out.println("No Applications Found !!!");
        }

        for(Applicationdetails app:applications){
            app.viewapplicants();
        }

    }
    
}
