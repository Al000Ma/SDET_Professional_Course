package week2;

public class EmployeeData05 {

    //data-instance
    int empid;
    String empName;

    //method instance
    public void display(){
        System.out.println("Employee Id is: "+empid);
        System.out.println("Employee Name is: "+empName);
    }

    public static void main(String[] args) {

        //object
        EmployeeData05 e1=new EmployeeData05();
        e1.empid=101;
        e1.empName="Alisa";
        e1.display();

        EmployeeData05 e2=new EmployeeData05();

        e2.display();//default value
        e2.empid=102;
        e2.empName="Anna";
        e2.display();

    }
}
