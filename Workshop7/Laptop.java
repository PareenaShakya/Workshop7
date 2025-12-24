package Workshop7;



public class Laptop
{
    String brand;
    int RAM;
    int price;
    
    Laptop(String brand,int RAM,int price)
    {
        this.brand=brand;
        this.RAM=RAM;
        this.price=price;
    }
    
    void RAM()
    {
        if(RAM>8)
        {
            System.out.println(brand+" "+RAM+"GB Rs."+price);
        }
       
    }
}