import java.util.*;
public class JobProvider {
    public void addjob(ArrayList<job>jobs,Scanner sc){
        sc.nextLine();
        System.out.println("enter job role");
        String role=sc.nextLine();
        System.out.println("enter job id");
        int id=sc.nextInt();
       // sc.nextLine();

        // System.out.println("enter job role");
        // String role=sc.nextLine();

        System.out.println("enter salaryin LPA");
        int salary=sc.nextInt();
        sc.nextLine();

        System.out.println("enter job skill");
        String skill=sc.nextLine();

        System.out.println("enter company");
        String company=sc.nextLine();

        System.out.println("enter year ");
        int year=sc.nextInt();
        sc.nextLine();
        
        jobs.add(new job(id, role, salary, skill, company,year));
        System.out.println("job added successfully");

    }
    public void viewJobs(ArrayList<job>jobs){
        if(jobs.isEmpty()){
            System.out.println("no jobs");
        }
        for(job j:jobs){
           j.viewjob();
        }
    }
    public void viewApplications(ArrayList<ApplicantDetails>applications){
        if(applications.isEmpty()){
            System.out.println("no applications yet");
        }else{
        for(ApplicantDetails applied:applications){
            applied.viewApplicants();
        }
    }
    }
}