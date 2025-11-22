package week2;

public class ThisKeywordDemo2_11 {

    public ThisKeywordDemo2_11 (){
        this("Hi");
        System.out.println("Default constructor");
    }

    public ThisKeywordDemo2_11(String msg)
    {
        //to call constructor use this () constructor
        //this();//default
        System.out.println("Parameterized constructor msg: "+msg);
    }

    public static void main(String[] args) {

        ThisKeywordDemo2_11 t1=new ThisKeywordDemo2_11();

    }
}
