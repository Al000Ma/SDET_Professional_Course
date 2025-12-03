package week2_ControlFlowStatements;

import java.util.Scanner;

public class Lab4_06 {
    public static void main(String[] args) {
        /*Write a program to print the largest of three
        numbers using if-else if*/

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number 1");
        int a=sc.nextInt();
        System.out.println("Enter number 2");
        int b=sc.nextInt();
        System.out.println("Enter number 3");
        int c=sc.nextInt();

        if (a>b && a>c){
            System.out.println("The largest number is: "+a);
        } else if (b>a && b>c) {
            System.out.println("The largest number is: "+b);
        } else {
            System.out.println("The largest number is: "+c);
        }

        /*Write a program to check whether a  character is a vowel or consonant
        using  switch case.*/
        System.out.println("Enter a letter");
        char ch=sc.nextLine().charAt(0);
        //Key==value
        switch(ch)//key
        {
            case 'a'://value
                System.out.println("a"+" is a vowel");
                break;//exit from switch
            case 'e':
                System.out.println("e"+" is a vowel");
                break;//exit from switch
            case 'i':
                System.out.println("i"+" is a vowel");
                break;//exit from switch
            case 'o':
                System.out.println("o"+" is a vowel");
                break;//exit from switch
            case 'u':
                System.out.println("u"+" is a vowel");
                break;//exit from switch
            default:
                System.out.println("Is a consonant");
        }

        /*Write a program to check whether the no.  entered from user is positive or negative.*/
        System.out.println("Write your number");
        long number=sc.nextLong();
        if (number<0) {
            System.out.println("Your number is negative");
        }else if (number>0){
            System.out.println("Your number is positive");
        }else {
            System.out.println("Your number is 0");
        }
    }
}
