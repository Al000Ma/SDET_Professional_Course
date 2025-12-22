package week3_05_OOP_Inheritance;

public class Child03 extends Parent03{

    /*RunTime polymorphism
    * child class override parent class methods
    */
    @Override
    public void color()
    {
        System.out.println("Yellow");
    }
    public static void main(String[] args) {

        //parent reference and parent object
        Parent03 p1=new Parent03();
        p1.color();//red

        //child class reference and child class object
        Child03 c1=new Child03();
        c1.color();//yellow

        //parent class reference and child class object
        Parent03 p2=new Child03();
        p2.color();//yellow
    }
}
