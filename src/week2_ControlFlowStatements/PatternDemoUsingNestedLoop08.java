package week2_ControlFlowStatements;

public class PatternDemoUsingNestedLoop08 {
    public static void main(String[] args) {
        //logic: row-->column--->data

        //* * * *
        //* * * *
        //* * * *
        //* * * *
        // rows
        for(int r=1;r<=4;r++)
        {
            //columns
            for (int c=1;c<=4;c++)
            {
                System.out.print("*"+" ");
            }
            //next row
            System.out.println();
        }

        System.out.println("*********************************************");
        //*
        //* *
        //* * *
        //* * * *
        // rows
        for(int r=1;r<=4;r++)
        {
            //columns
            for (int c=1;c<=r;c++)
            {
                System.out.print("*"+" ");
            }
            //next row
            System.out.println();
        }

        System.out.println("*********************************************");
        //      *
        //    * *
        //  * * *
        //* * * *
        // rows
        for(int r=1;r<=4;r++)
        {
            //columns
            for (int c=4;c>=r;c--)
            {
                System.out.print("*"+" ");
            }
            //next row
            System.out.println();
        }

        System.out.println("*********************************************");
        //1
        //1 2
        //1 2 3
        //1 2 3 4
        //rows
        for(int r=1;r<=4;r++)
        {
            //columns
            for (int c=1;c<=r;c++)
            {
                System.out.print(c+" ");
            }
            //next row
            System.out.println();
        }

        System.out.println("*********************************************");
        //1
        //2 2
        //3 3 3
        //4 4 4 4
        for(int r=1;r<=4;r++)
        {
            //columns
            for (int c=1;c<=r;c++)
            {
                System.out.print(r+" ");
            }
            //next row
            System.out.println();
        }

        System.out.println("*********************************************");
        //1
        //2 3
        //4 5 6
        //7 8 9 10
        int num=1;
        for(int r=1;r<=4;r++)
        {
            //columns
            for (int c=1;c<=r;c++)
            {
                //System.out.print(num+" ");
                //num++;
                System.out.print((num++)+" ");
            }
            //next row
            System.out.println();
        }
    }
}
