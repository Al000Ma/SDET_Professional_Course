package week4_01_OOP_Inheritance;

//final class Demo{
class Demo{
        final int price=2000;

        public final void display()
        {
            System.out.println("Product price is: "+price);
        }
    }

    public class FinalKeyword02 extends Demo//the type FinalKeyword cannot subclass the final class Demo
    {
        /*@Override
        public void display() ////Cannot override the final method from Demo
        {
            System.out.println("Updated product price is: "+(price+1000));
        }*/

        public static void main(String[] args)
        {
            FinalKeyword02 f1=new FinalKeyword02();
            System.out.println("Old price is: "+f1.price);
            //f1.price=4000;//cannot assign a value to final variable "price"
            System.out.println("Updated one: "+f1.price);
            f1.display();

        }
    }

