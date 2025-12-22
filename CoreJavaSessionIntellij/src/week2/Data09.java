package week2;

public class Data09 {

    int id; //data

    //constructor-by default it get called by jvm
    Data09(){
        System.out.println("This is default constructor calling");
        System.out.println("Value of id is: "+id);
    }

    //parameterized
    Data09 (int i)//i=101
    {
        System.out.println("This is parameterized constructor calling!");
        //assign data to instance variable
        //current class variable or method we use in java this keyword

        this.id=i;
        System.out.println("Current value of id is: "+id);
    }

    //method
    public void show() {
        System.out.println("This is method calling");
    }

    public static void main(String[] args) {

        System.out.println("This is main() calling");

        Data09 d1=new Data09();//call default constructor
        d1.show();//calling method

        //parameterized
        Data09 d2=new Data09 (101);//call

        /*
         * this keyword helps us to call method/constructor
         * this keyword helps us to understand difference between local variable and instance variable
         */

        AccessModifierTest1_12 a2=new AccessModifierTest1_12();
        System.out.println("I am the same package in a different class");
        System.out.println(a2.id);//default
        System.out.println(a2.name);//public
        //I can´t access private information
    }
}
