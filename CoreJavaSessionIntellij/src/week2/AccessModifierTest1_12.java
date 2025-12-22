package week2;

public class AccessModifierTest1_12 {

    //data=instance class
    int id=101;//default
    public String name="Alisa";
    private long phone=671665286;

    public static void main(String[] args) {

        //object of a class
        AccessModifierTest1_12 a1=new AccessModifierTest1_12();
        System.out.println("Within a same class");
        System.out.println(a1.id);
        System.out.println(a1.name);
        System.out.println(a1.phone);

    }
}
