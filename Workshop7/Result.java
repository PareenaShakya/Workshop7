package Workshop7;



public class Result
{
    double subject1;
    double subject2;
    double subject3;
    
    void totalmarks()
    {
        double totalmarks=subject1+subject2+subject3;
        System.out.println(totalmarks);
    }
    
    void totalpercentage()
    {
        double totalmarks=subject1+subject2+subject3;
        double totalpercentage=(totalmarks/300)*100;
        System.out.println(totalpercentage+"%");
    }
    
    void displayresult()
    {
        System.out.println("Subject 1: " + subject1);
        System.out.println("Subject 2: " + subject2);
        System.out.println("Subject 3: " + subject3);
        totalmarks();
        totalpercentage();
        System.out.println();
    }
}