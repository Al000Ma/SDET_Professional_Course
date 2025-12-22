package week3_03_OOP_Encapsulation01;

public class EncapsulationDemo01 {

    //data+Method

    public static void main(String[] args)
    {
        Employee01 emp1=new Employee01();
        emp1.display();
        //emp1.id=201;
        //emp1.name="Siya";

        emp1.setId(301);
        emp1.setName("Siya");
        emp1.display();
    }
}
