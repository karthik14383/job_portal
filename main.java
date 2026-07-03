import java.util.ArrayList;
import java.util.Scanner;

public class main{
    public static void main(String[] args){
        ArrayList<job> jobs=new ArrayList<>();
        ArrayList<ApplicantDetails> applications=new ArrayList<>();
        JobProvider jobprovider=new JobProvider();
        jobSeeker jobseeker=new jobSeeker();
        Scanner sc=new Scanner(System.in);
        while (true) { 
            System.out.println("WELCOME TO JOB PORTAL");
            System.out.println("Enter an option");
            System.out.println("1==>Job provider");
            System.out.println("2==>Job seeker");
            System.out.println("3==>Exit");
            int choice=sc.nextInt();
             int option;
            switch (choice) {
                case 1:
                    do { 
                        System.out.println("Enter an option");
                        System.out.println("1==>add Job");
                        System.out.println("2==>View jobs");
                        System.out.println("3==>Applications");
                        System.out.println("4==>Back");
                        option=sc.nextInt();
                        switch (option) {
                                case 1:
                                    jobprovider.addjob(jobs, sc);                 
                                    break;
                                case 2:
                                    // System.out.println("All jobs are view here");
                                    jobprovider.viewJobs(jobs);
                                    break;
                                case 3:
                                     //System.out.println("All applications are here");
                                     jobprovider.viewApplications(applications);
                                     break;
                                // case 4:
                                //     return;
                            default:
                                if(option>4)
                                System.out.println("enter valid option");
                                break;
                        }
                    } while (option!=4);
                    break;
                    case 2: 
                    do { 
                        System.out.println("Enter an option");
                        System.out.println("1==>view jobs");
                        System.out.println("2==>Filter by year");
                        System.out.println("3==>Apply job");
                        System.out.println("4==>Back");
                        option=sc.nextInt();
                        switch (option) {
                            case 1:
                                    System.out.println("All jobs are view here");
                                    jobprovider.viewJobs(jobs);
                                     break;
                            case 2:
                                   jobseeker.filterByYear(jobs, sc);
                                    break;
                            case 3:
                                  jobseeker.applyjob(applications,jobs, sc);
                                     break;
                                // case 4:
                                //     return;
                            default:
                                if(option>4)
                                System.out.println("enter valid option");
                                break;
                        }
                    } while (option!=4);
                        break;
                    case 3:
                        System.out.println("Thankyou");
                       return;
                    default:
                            System.out.println("enter valid option");
                            break;
                            
                    
        
            }
     
        }
    
        
    }
}