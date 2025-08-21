class car{
    private String brand;
    private String model;
    private double price;
    //setter methods
    public void setBrand(String b)
    {
        this.brand=b;
    }
    public void setModel(String m)
    {
        this.model=m;
    }
    public void setPrice(double p)
    {
        this.price=p;
    }
    //getter methods
    public String getBrand()
    {
        return this.brand;
    }
    public String getModel()
    {
        return this.model;
    }
    public double getPrice()
    {
        return this.price;
    }
    public void displayDetails()
    {
        System.out.println("CAR DETAILS:");
        System.out.println("Brand:"+brand);
        System.out.println("Model:"+model);
        System.out.println("Price:"+price);
    }
}
//main class
public class GetterandSetter
{
    public static void main(String[] args)
    {
        car c1=new car();
        c1.setBrand("Toyota");
        c1.setModel("Corolla");
        c1.setPrice(1500000);

    //second object
        car c2=new car();
        c2.setBrand("Honda");
        c2.setModel("Civic");
        c2.setPrice(100000);
    
//using displaydetail method
c1.displayDetails();
c2.displayDetails();
System.out.println("Displaying with getters");
System.out.println("Calling getters for c1");
String x=c1.getBrand();
String y=c1.getModel();
double z=c1.getPrice();
System.out.println("Brand of car is:"+x+"Model is:"+y+"Price is:"+z);
System.out.println("Displaying with getters");
System.out.println("Calling getters for c2");
String a=c2.getBrand();
String b=c2.getModel();
double c=c2.getPrice();
System.out.println("Brand of car is:"+a+"Model is:"+b+"Price is:"+c);
}
}
   

