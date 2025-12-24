package Workshop7;



public class Mobile
{
    String brand;
    int price;
    void isAffordable() 
    {
        if (price < 20000) 
        {
            System.out.println(brand+" is Affordable");
        } 
        else 
        {
            System.out.println(brand+" is Not Affordable");
        }
    }
}