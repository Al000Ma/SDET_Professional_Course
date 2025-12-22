package week4_03_OOP_DataAbstraction;

public class HDFC02 implements RBI02{

    public void custDetails()
    {
        System.out.println("HDFC.....Customer details()");
    }

    @Override
    public void withdraw() {

        System.out.println("HDFC.....Withdraw()");

    }

    @Override
    public void deposite() {

        System.out.println("HDFC.....Deposite()");

    }

    @Override
    public void rateOfInterest() {

        System.out.println("HDFC.....RateOfInterest: 8%");

    }
}
