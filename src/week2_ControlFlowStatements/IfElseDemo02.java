package week2_ControlFlowStatements;

import java.util.Scanner;

public class IfElseDemo02 {
    public static void main(String[] args) {
        //If else for validating true and false both conditions
        //Accept two numbers from user and find the largest one

        Scanner sc=new Scanner(System.in);
        /*System.out.println("Enter two numbers");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        if (num1>num2){
            System.out.println (num1+" is larger than "+num2);
        }
        else {
            System.out.println (num2+" is larger than "+num1);
        }*/

        //Accept from user a number and test it if it is even or odd
        System.out.println("Enter your number");
        int num= sc.nextInt();

        if (num%2==0)
        {
            System.out.println("Your number is even");
        }
        else
        {
            System.out.println("Your number is odd");
        }
    }
}
