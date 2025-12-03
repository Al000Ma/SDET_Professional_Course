package week3_05_OOP_Inheritance;

public class TestCar02 {
    public static void main(String[] args) {
        BMW02 b1=new BMW02();
        b1.autoEngine();//individual
        b1.start();//inherited method
        b1.refule();//inherited method
        b1.stop();//inherited method
        b1.autoBreak();
        b1.price();

        System.out.println("********************");

        Car02 c1=new Car02();
        c1.start();//individual
        c1.refule();//individual
        c1.stop();//individual
        c1.autoBreak();
        c1.price();

        System.out.println("********************");

        Audi02 a1=new Audi02();
        a1.autoGear();//individual
        a1.start();//inherited method
        a1.refule();//inherited method
        a1.stop();//inherited method
        a1.autoBreak();
        a1.price();
    }
}
