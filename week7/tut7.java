package week7;


/**
 * Write a description of class tut7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class tut7
{
    public static void main(String[] args)
    {
        //className variable= new className();
        Student s1= new Student();
        s1.collegeId= 1011;
        s1.name="Pareena";
        s1.age=18;
        
        s1.study();
        System.out.println(s1.collegeId);
        System.out.println(s1.name);
        System.out.println(s1.age);
        
        
        Student s2=new Student();
        s2.collegeId=1012;
        s2.name="Sofiya";
        s2.age=19;
        
        System.out.println(s2.collegeId);
        System.out.println(s2.name);
        System.out.println(s2.age);
        
        
        Student s3= new Student();
        s3.collegeId=1013;
        s3.name="Nikisha";
        s3.age=19;
        
        System.out.println(s3.collegeId);
        System.out.println(s3.name);
        System.out.println(s3.age);
    }
}