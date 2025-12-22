package week4_02;

public class Data01 {
    //data
    int id;

    //constructor - by default it get called by JVM
    Data01()
    {
        System.out.println("This is default constructor calling!");
        System.out.println("Value of id is: "+id);
    }

    //Parameterized
    Data01 (int i)//i=101
    {
        System.out.println("This is parameterized constructor calling!");
        //assign data to instance variable
        //current class variable or method we use in java this keyword
        this.id=i;
        System.out.println("Current value of id is: "+id);

    }

    //method
    public void show()
    {
        System.out.println("This is method calling!");
    }




    public static void main(String[] args) {

        System.out.println("This is main() calling!");

        Data01 d1=new Data01();//call defaultconstructor
        d1.show();//calling method

        //parameterized
        Data01 d2=new Data01 (101);//call

        /*
         * this keyword help us to call method/constructor
         * this keyword help us to understand difference local variable and instance variable
         */


        AccessModifierProtected01 a2 = new AccessModifierProtected01 ();

        System.out.println("I am the same package in different class");

        System.out.println(a2.id);//default
        System.out.println(a2.name);//public
        System.out.println(a2.acno);//protected

    }
}
