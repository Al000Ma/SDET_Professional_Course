package week4_03_OOP_DataAbstraction;

public class TestBank02 {
    public static void main (String[] args) {
        //parent class reference and child class object=parent
        RBI02 r1=new HDFC02();
        r1.withdraw();
        r1.deposite();
        r1.rateOfInterest();

        System.out.println("**********************************");

        HDFC02 cust1=new HDFC02();
        cust1.custDetails();//individual method
        cust1.withdraw();//inherited abstract method
        cust1.deposite();
        cust1.rateOfInterest();
    }
}
