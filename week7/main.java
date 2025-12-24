package week7;


/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class main
{
    public static void main(String[] args)
    {
        Car c1= new Car();
        c1.model= "Tata Nexon";
        c1.brand= "suvs";
        c1.color= "black";
        c1.weight= 250;
        
        System.out.println(c1.model);
        System.out.println(c1.brand);
        System.out.println(c1.color);
        System.out.println(c1.weight);
        
        Car c2= new Car();
        c2.model= "Tesla Model Y";
        c2.brand= "evs";
        c2.color= "red";
        c2.weight= 220;
        
        System.out.println(c2.model);
        System.out.println(c2.brand);
        System.out.println(c2.color);
        System.out.println(c2.weight);
    }         
}