package week3_05_OOP_Inheritance;

public class Audi02 extends Car02{
    public void autoGear()
    {
        System.out.println("Audi.....autoGear()");
    }

    @Override
    public void price()
    {
        System.out.println("Audi.......40Euro");
    }
}
