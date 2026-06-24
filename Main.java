
import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    static  void jobs(){
      System.out.println("full stack  developer");
      System.out.println("back end developer");
      System.out.println("Api calling");
    }
public static void main(String[] args) {
    ArrayList<job> jobs=new ArrayList<>();// here job class contains details given by the job provider
    ArrayList<Applicationdetails> applications=new ArrayList<>();// here applicationdetails is the class contains details given by the user
    Scanner sc =new Scanner(System.in);
    jobprovider j=new jobprovider();
    jobseeker j1=new jobseeker();
   // Applicationdetails app=new Applicationdetails(null, 0, null, 0, 0, 0)

    while (true) {
        System.out.println("welcome to job portal");
        System.out.println("-------Enter an  option---------");
        System.err.println("1==> job provider");
        System.out.println("2==>  job seeker");
        System.out.println("3==> Exit");
        System.out.println("-------------------------------");
        int choice =sc.nextInt();
        int option;
        switch (choice) {
            case  1 :
                do {
                System.out.println("---------select the option--------");
                System.out.println("1==> Add job");
                System.out.println("2==> view jobs ");
                System.out.println("3==> Applications");
                System.out.println("4==>exit");
                System.out.println("...................................");
                option=sc.nextInt();
                switch(option){
                case 1:
                    // System.out.println("job id");
                    // System.out.println("job role");
                    // System.out.println("salary");
                    // System.out.println("skills");
                    // System.out.println("enter the company");
                    // System.out.println("enter the year");
                    j.addjob(jobs, sc);
                    break;
                case  2:
               // System.out.println("All  jobs are show here");
                 j.viewJobs(jobs);
                break;
                case 3:
                 //   System.out.println("All  applicants are shown here");
                    j.view(applications);
                    break;
                    case 4:
                        break;
                }
               } while (option!=4);

              
                System.out.println("job provider");
                break;
            case 2:
                do {
                     System.out.println(".........select option..........");
                    System.out.println("1-->view jobs");
                    System.out.println("2-->filter by year");
                    System.out.println("3-->Apply job");
                    System.out.println("4-->back");
                    System.out.println("----------------------------------");
                    option=sc.nextInt();
                    // if (option==4) {
                    //     break;
                    // }
                    switch (option) {
                        
                        case 1 :
                          //  System.out.println("viewjobs");
                            j.viewJobs(jobs);
                            break;
                        case 2:
                            //System.out.println("filter by year");
                            j1.fliterByYear(jobs, sc);
                            break;
                        case 3:
                            System.out.println("apply  job");
                            j1.addforjob(applications, sc);
                            case 4:
                                break;
                        default:
                            System.out.println("enter valid choice");
                            break;
                    }

                } while (option!=4);
                    System.out.println("job seeker");
                   break;
                

            case 3:
                    System.out.println("exit");
                    return;
            default:
                System.out.println("enter the  valid option");
               
        }
        
    }
   
}
}
