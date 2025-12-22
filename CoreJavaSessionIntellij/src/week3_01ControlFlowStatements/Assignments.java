package week3_01ControlFlowStatements;

import java.util.Scanner;

public class Assignments {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       /* System.out.println("Enter a number");
        int num= sc.nextInt();

        for(int i=1; i<=10;i++)
        {
            System.out.println(num*i);
        }*/
        for(int no=1; no<=10;no++)//rows
        {
            for(int i=1; i<=10;i++)//columns
            {
                System.out.print(no*i+"\t"); //All tables are printed. \t is tab
            }
            System.out.println(" ");//next row
        }


    }
}
