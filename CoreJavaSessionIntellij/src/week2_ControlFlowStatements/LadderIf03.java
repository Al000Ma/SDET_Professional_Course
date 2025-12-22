package week2_ControlFlowStatements;

import java.util.Scanner;

public class LadderIf03 {
    public static void main(String[] args) {
        /*
         * Collection of characters are simply defined as String
         * to read single character first read data as String then
         * use charAt (index) and read single character
         */

        //Multiple conditions
        Scanner sc = new Scanner(System.in);
        /*System.out.println("Enter character");
        char ch=sc.nextLine().charAt(0);

        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
        {
            System.out.println(ch+" is a vowel");
        }
        else
        {
            System.out.println(ch+" is not a vowel");
        }*/

        /*if(ch=='a')
        {
            System.out.println(ch+" is a vowel");
        }
        else if(ch=='e')
        {
            System.out.println(ch+" is a vowel");
        }
        else if(ch=='i')
        {
            System.out.println(ch+" is a vowel");
        }
        else if(ch=='o')
        {
            System.out.println(ch+" is a vowel");
        }
        else if(ch=='u')
        {
            System.out.println(ch+" is a vowel");
        }
        else
        {
            System.out.println(ch+" is not a vowel");
        }*/

        /*
         * Operators we can use only for primitive data
         * To perform operations on String/Object we use Methods
         *
         *
         * To test equality of a string
         * 1. equals()-case sensitive
         * 2. equalsIgnoreCase()- not case sensitive
         */

        /*String s1="Hello";
        String s2="HELLO";
        System.out.println(s1.equals(s2));//false
        System.out.println(s1.equalsIgnoreCase(s2));//true*/

        System.out.println("Enter a browser name");
        String bname=sc.nextLine();

        if(bname.equalsIgnoreCase("chrome")){
            System.out.println("Test case is executing on Chrome");
        }
        else if(bname.equalsIgnoreCase("firefox"))
        {
            System.out.println("Test case is executing on Firefox");
        }
        else if(bname.equalsIgnoreCase("edge"))
        {
            System.out.println("Test case is executing on Edge");
        }
        else
        {
            System.out.println("Invalid browser");
        }
    }
}
