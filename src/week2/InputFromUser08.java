package week2;

import java.util.Scanner;

public class InputFromUser08 {
    public void add(int a,int b){
        System.out.println("Addition is: "+(a+b));
    }

    public int sub(int a,int b)
    {
        return (a-b);
    }
    public static void main(String[] args) {
        /*
        * Scanner is predefined class in Java
        * System.in is input stream to read data*/

        InputFromUser08 c1=new InputFromUser08();

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter two numbers");

        int a=sc.nextInt();
        int b=sc.nextInt();

        c1.add(a,b);//run time parameter passing without return

        int res=c1.sub(a,b); //run time parameter passing with return
        System.out.println("Subtraction is: "+res);

        /*System.out.println("Enter your name");
        String name=sc.next();
        System.out.println("Hello "+ name);

        System.out.println("Enter your age");
        int age=sc.nextInt();
        System.out.println("Your age is: "+age);*/
    }

}
