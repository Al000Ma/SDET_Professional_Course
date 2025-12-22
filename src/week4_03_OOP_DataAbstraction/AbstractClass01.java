package week4_03_OOP_DataAbstraction;

public abstract class AbstractClass01 {

    /*
     * This is a class can have
     * 1.Implemented method
     * 2.Abstract method-Method without body
     *
     * Class object we can't create
     * All the abstract methods implemented by the child class
     *
     * Partial abstraction is possible
     */

    public void accept()
    {
        System.out.println("Fully implemented method");
    }

    //abstract method
    public abstract void show();//you need to change the name of the class as an abstract also

    public static void main(String[] args) {
        //AbstractClass01 a1=new AbstractClass01();//Cannot instantiate the type AbstractClass01
    }
}
