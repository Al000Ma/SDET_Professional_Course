package week4_03_OOP_DataAbstraction;

public class ChildClass01 extends AbstractClass01{

    /*
     * Child has to implement all the abstract methods from parent
     */

    public void add()
    {
        System.out.println("Addition is: "+(10+10));
    }

    public static void main(String[] args) {

        System.out.println("Scenario 1: Child class reference and child class Object");
        ChildClass01 c1=new ChildClass01();
        c1.accept();// inherited method
        c1.add();//individual method
        c1.show();// inherited abstract method

        System.out.println("Scenario 2: Parent class ref and child class Object");
        AbstractClass01 a1=new ChildClass01();
        a1.accept();
        a1.show();
    }

    @Override
    public void show() {
        System.out.println("This is implemented by child");
    }



}
