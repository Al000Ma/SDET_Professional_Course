package week3_03_OOP_Encapsulation01;

public class Employee01 {

    private int id = 101;
    private String name = "Seema";

    //public method for data-setter and getter(just for data update)

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //business logic
    public void display() {
        System.out.println("Employee id: "+id);
        System.out.println("Employee name: "+name);

    }


}
