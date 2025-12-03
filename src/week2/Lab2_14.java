package week2;

public class Lab2_14 {
    /*Write a program where you declare all 3 different types
     of variables, a member function and print the value of each variable.*/
    int instanceVar=10;
    static int staticVar=20;
    //Member function
    void showValues(){
        int localVar=30;

        System.out.println("Instance variable: "+instanceVar);
        System.out.println("Static variable: "+staticVar);
        System.out.println("Local variable: "+localVar);
    }

    /*Define a class and create its objects, define its
      attributes, constructors and member functions.*/
    static class TV {
        //attributes
        String name;
        int inch;
        String smart;

        //constructor
        TV(String n, int i, String s){
            name=n;
            inch=i;
            smart=s;
        }
        //member function
        void show(){
            System.out.println("This is "+name+" and it is a "+smart+" TV. Inches: "+inch);
        }
    }

    public static void main(String[] args) {
        Lab2_14 obj = new Lab2_14();// Create an object of the class
        obj.showValues();// Call the member function

        System.out.println("**********************************************************");
        /*Write a program where to swap values of two float variables.*/
        float n1=5.3f;
        float n2=8.7f;
        System.out.println("Before swapping first float is "+n1+" and second float is "+n2);

        float temp=n1;
        n1=n2;
        n2=temp;
        System.out.println("After swapping first float is "+n1+" and second float is "+n2);

        System.out.println("**********************************************************");
        TV tv=new TV("LG", 54, "Smart");//create object
        tv.show();//call member function
    }
}
