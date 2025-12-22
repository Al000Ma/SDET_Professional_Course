package week4_03_OOP_DataAbstraction;
//Multiple inheritance in Java
public class NobelHospital03 implements IMA03, USMA03{
    public void medicalService()
    {
        System.out.println("Nobel......Medical Service");
    }

    @Override
    public void physioService() {
        System.out.println("Nobel......Physio Service");
    }

    @Override
    public void dentalService() {
        System.out.println("Nobel......Dental Service");
    }

    @Override
    public void cardioService() {
        System.out.println("Nobel......Cardio Service");
    }

    @Override
    public void neroService() {
        System.out.println("Nobel......Nero Service");
    }

    @Override
    public void covid19Test() {
        System.out.println("NobelHS......covid19Test Service");
    }
}
