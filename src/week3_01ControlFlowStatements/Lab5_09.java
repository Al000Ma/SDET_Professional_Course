package week3_01ControlFlowStatements;

import java.util.Scanner;

public class Lab5_09 {
    public static void main(String[] args) {
        //Write a number to print the table of 5, first 10 values.
       /* int multiplier=5;
        int numberOfValues = 10;

        System.out.println("Multiplication Table of " + multiplier + ":");

        for (int i = 1; i <= numberOfValues; i++) {
            int result = multiplier * i;
            System.out.println(multiplier + " * " + i + " = " + result);
        }*/

        //Write a program to display prime numbers between two numbers where you get the 2
        //inputs for the range, from the user.
        Scanner sc=new Scanner(System.in);
        /*System.out.println("Enter the starting number of the range");
        int start=sc.nextInt();
        System.out.println("Enter the ending number of the range");
        int end=sc.nextInt();

        System.out.println("Prime numbers between " + start + " and " + end + ":");

        for (int i=start; i <=end;i++){
            if (isPrime(i)){

                System.out.println(i+" ");
            }
        }*/

        //A college professor is trying to compute marks and grades for her class of 60 students.
        //There are 5 subjects that she needs to mark them on and then, accordingly print their grades.
        //Let's see how we can help her using loops and conditional statements.

        //The five subjects are: Electronics; Engineering Drawing; Civil; Mechanical; Maths.

        //Total Marks - Grades: Below 40 - Poor; 40-60 - Average; 60to75 - Good; 75 and above - Very Good;
        //90 and above - Excellent


    }
    //2. Member function to check if a number is prime
    static boolean isPrime(int num) {
        if (num <= 1) return false;

        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
