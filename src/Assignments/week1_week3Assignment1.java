package Assignments;

import java.util.Scanner;

public class week1_week3Assignment1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        //1. Write a program to calculate the factorial of a number using while loop.
        //The factorial of a positive number n is given by:  factorial of n (n!) = 1 * 2 * 3 * 4 * ... * n
        /*System.out.println("Write your number: ");
        int num= sc.nextInt();
        long factorial=1;
        int n=1;

        while(n<=num)
        {
            factorial *= n; //factorial = factorial * n;
            n++;
        }

        System.out.println("Factorial of "+num+" is: "+factorial);*/

        //2. Write a program to print fibonacci series (10 values).
        //A series where the next term is the sum of previous two terms.
        //The first two terms of the Fibonacci sequence is 0 followed by 1.
        //The Fibonacci sequence: 0, 1, 1, 2, 3, 5, 8, 13, 21, ...



        // 3. Write a program to sort the elements of an array in ascending order.



        //4. Write a program to check current year is leap year or not. User will
        //enter year value.
        /*System.out.println("Write a year");
        int year= sc.nextInt();
        if (year%400==0){
            System.out.println("This is a leap year");
        } else if (year%100==0 && year%400!=0) {
            System.out.println("This is not a leap year");
        } else if (year%4==0) {
            System.out.println("This is a leap year");
        }else {
            System.out.println("This is not a leap year");
        }*/

        /*if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {//another way
            System.out.println("Leap year");
        } else {
            System.out.println("Not a leap year");
        }*/

        //5. Write a program to print first 10 prime numbers. //2, 3, 5, 7, 11, 13, 17....
        /*int count = 0;   // how many primes found
        int num = 2;     // numbers to test, starting from 2

        while (count < 10) {   // stop after finding 10 primes
            boolean isPrime = true;

            // check if num is prime
            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(num);
                count++;       // found a prime → increase counter
            }

            num++;            // test next number
        }*/

        //6. Write a program to calculate area of triangle. User will enter the values
        //for base and height of the triangle
        /*System.out.println("Write base of a triangle: ");
        double base=sc.nextDouble();
        System.out.println("Write height of a triangle: ");
        double height=sc.nextDouble();

        double area=(base*height)/2;
        System.out.println("The area of the triangle is: "+area);*/

        //7. Write a program to print the sum of first 20 natural numbers.
        /*int a=1;
        int sum=0;
        while(a<=20)
        {
            sum += a;
            a++;
        }
        System.out.println("Sum of first 20 natural numbers is: "+sum);*/

        /*int sum=0;
		for (int i=1;i<=20;i++)
		{
			sum=sum+i;
		}
		System.out.println(sum);*/ //Another example using for


        //8. Write a program to reverse the elements of an array where the
        //array size as well as the array values are entered by the user.



        //9. Write a program to print only even numbers till 50.
        /*for (int i=1;i<=50;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }*/

        /*for (int i = 2; i <= 50; i += 2) {//i += 2    =    i = i + 2;//second option
            System.out.println(i);
        }*/

        //10. Write a program to print this output using two-dimensional array.
        //		  Triangle array
        //		  0
        //		  00
        //		  000
        //		  0000
        //		  00000
        //		  000000
        //		  0000000
        //		  00000000
        //		  000000000
        //		  0000000000

        /*int arr[][]= {{0},{0,0},{0,0,0},{0,0,0,0},{0,0,0,0,0},{0,0,0,0,0,0},{0,0,0,0,0,0,0},{0,0,0,0,0,0,0,0},{0,0,0,0,0,0,0,0,0},{0,0,0,0,0,0,0,0,0,0}};
        for (int i[]:arr)//i holds rows
        {
            for(int j:i)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }*/
    }
}
