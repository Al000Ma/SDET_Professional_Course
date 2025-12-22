package week5_exceptionHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class CompileTimeExceptions02 {
    public static void main(String[] args) throws IOException, InterruptedException
    {
        //File f1=new File("File path");
        //FileInputStream fs=new FileInputStream(f1);

        System.out.println("Program started!");
        Thread.sleep(4000);
        System.out.println("Program ends!");

        System.in.read();
    }
}
