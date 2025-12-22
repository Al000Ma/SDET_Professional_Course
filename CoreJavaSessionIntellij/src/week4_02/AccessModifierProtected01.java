package week4_02;

public class AccessModifierProtected01 {

    //data=instance type
    int id = 101;//default
    public String name = "Sarang";
    private long phno = 987654321;
    protected int acno=656576;

    public static void main(String[] args) {

        //object of a class
        AccessModifierProtected01 a1 = new AccessModifierProtected01 ();
        System.out.println("Within a same class");
        System.out.println(a1.id);
        System.out.println(a1.name);
        System.out.println(a1.phno);
        System.out.println(a1.acno);

    }

}
