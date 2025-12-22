package week3_05_OOP_Inheritance;

class A
{
    public void m1()
    {
        System.out.println("M1 is calling!");
    }
}
class B extends A//A is parent and B is child - Single level inheritance
{
    public void m2()
    {
        System.out.println("M2 is calling!");
    }
}
class C extends B//B is parent and C is child-Multilevel Inheritance
{
    public void m3()
    {
        System.out.println("M3 is calling!");
    }
}
class D extends A //A is parent and D is child-Hierarchical Inheritance
{
    public void m4()
    {
        System.out.println("M4 is calling!");
    }
}
/*
 * Multiple inheritance and Hybrid inheritance we can achieve in java using interface
 */
//class X extends B, D//error-Class cannot extend multiple classes

public class InheritanceDemo01 {

    public static void main(String[] args) {

        System.out.println("Scenario 1: Parent class reference and parent class object->Parent Class");

        A a1=new A();
        a1.m1();

        //for C class B is parent

        //B b3=new B();
        //b3.m1();
        //b3.m2();

        System.out.println("Scenario 2: Child class reference and child class object->Parent Class+Child Class");

        D d1= new D();
        d1.m1();
        d1.m4();

        //C c1= new C();
        //c1.m1();
        //c1.m2();
        //c1.m3();

        //B b1=new B();
        //b1.m2();
        //b1.m1();

        System.out.println("Scenario 3: Parent class reference and child class object->Parent Class");

        //A a2=new B();
        //a2.m1();

        //B b2=new C();
        //b2.m1();
        //b2.m2();

        A a2=new D();
        a2.m1();
/*
        System.out.println("Scenario 4: Child class reference and Parent class object->Invalid");
        //B b2=new A();//error*/
    }
}
