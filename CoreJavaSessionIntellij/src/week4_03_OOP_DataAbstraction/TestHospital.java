package week4_03_OOP_DataAbstraction;

public class TestHospital {
    public static void main(String[] args) {
        //child class reference and child class object
        NobelHospital03 n1=new NobelHospital03();
        n1.cardioService();
        n1.dentalService();
        n1.medicalService();
        n1.neroService();
        n1.physioService();
        n1.covid19Test();

        System.out.println("********************************");

        IMA03 i1=new NobelHospital03();
        i1.dentalService();
        i1.physioService();
        i1.covid19Test();

        System.out.println("********************************");

        USMA03 u1=new NobelHospital03();
        u1.cardioService();
        u1.neroService();
        u1.covid19Test();
    }
}
