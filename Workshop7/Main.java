package Workshop7;



public class Main
{
    public static void main(String[] args)
    {
        Book b1=new Book();
        b1.title="Ugly Love";
        b1.author="Colleen Hoover";
        b1.price=750;
        System.out.println(b1.title);
        System.out.println(b1.author);
        System.out.println(b1.price);
        
        Book b2=new Book();
        b2.title="Harry Potter";
        b2.author="J.K Rowling";
        b2.price=900;
        System.out.println(b2.title);
        System.out.println(b2.author);
        System.out.println(b2.price);
        
        
        Rectangle r1=new Rectangle();
        r1.length=15;
        r1.breadth=10;
        System.out.println(r1.length);
        System.out.println(r1.breadth);
        r1.area();
        
        Rectangle r2=new Rectangle();
        r2.length=30;
        r2.breadth=45;
        System.out.println(r2.length);
        System.out.println(r2.breadth);
        r2.area();
        
        
        Employee e1=new Employee();
        e1.id=1;
        e1.name="Tom";
        e1.salary=50000;
        System.out.println(e1.id);
        System.out.println(e1.name);
        System.out.println(e1.salary);
        
        Employee e2=new Employee();
        e2.id=2;
        e2.name="John";
        e2.salary=90000;
        System.out.println(e2.id);
        System.out.println(e2.name);
        System.out.println(e2.salary);
        
        Employee e3=new Employee();
        e3.id=3;
        e3.name="Ken";
        e3.salary=100000;
        System.out.println(e3.id);
        System.out.println(e3.name);
        System.out.println(e3.salary);
        
        System.out.println("Details of employee with highest salary:");
        if(e1.salary>e2.salary && e1.salary>e3.salary)
        {
            System.out.println(e1.id);
            System.out.println(e1.name);
            System.out.println(e1.salary);
        }
        else if(e2.salary>e1.salary && e2.salary>e3.salary)
        {
            System.out.println(e2.id);
            System.out.println(e2.name);
            System.out.println(e2.salary);

        }
        else
        {
            System.out.println(e3.id);
            System.out.println(e3.name);
            System.out.println(e3.salary);    
        }
        
        
        Laptop l1 = new Laptop("Dell", 8, 75000);
        Laptop l2 = new Laptop("HP", 16, 95000);
        Laptop l3 = new Laptop("Lenovo", 8, 88000);
        System.out.println("RAM greater than 8GB:");
        l1.RAM();
        l2.RAM();
        l3.RAM();
        
        
        Mobile m1=new Mobile();
        m1.brand = "Samsung";
        m1.price = 88000;
        m1.isAffordable();
        
        Mobile m2=new Mobile();
        m2.brand = "Apple";
        m2.price = 165000;
        m2.isAffordable();
        
        Mobile m3=new Mobile();
        m3.brand = "Redmi";
        m3.price = 18000;
        m3.isAffordable();
        
        Result R1 = new Result();
        R1.subject1 = 82.5;
        R1.subject2 = 76.0;
        R1.subject3 = 91.5;
        R1.displayresult();
        
        Result R2 = new Result();
        R2.subject1 = 68.0;
        R2.subject2 = 72.5;
        R2.subject3 = 85.0;
        R2.displayresult();
        
    }
}