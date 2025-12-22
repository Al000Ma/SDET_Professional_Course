package week1;

public class VariableDemo03 {
    //int x=10;
    //int $d=100;
    //int _r=10;
    //int student_id=101;

    /*
     * instance variable get the memory at the time object create
     * instance variable get the separate memory for every separate object
     */
    int id=101;//instance
    String name="Alisa";

    static String cname="AISSPMS";

    /*
     * static keyword use for memory management
     * ------------------------------------------
     * anything common to all objects then declare data as static
     * static data gets the memory inside class load area only one time
     * & same memory it will share with all object
     *
     * inside meta space
     */

    //instance method=object
    public void show(){
        int marks=90;//local variable
        System.out.println("Marks from show(): "+marks);
    }

    //instance method=object
    public void display(){
        int marks=80;//local variable
        System.out.println("Marks from display(): "+marks);
    }

    public static void main(String[] args){

        int marks=100;//local variable
        System.out.println("Marks from main(): "+marks);

        //calling function
        VariableDemo03 v1=new VariableDemo03();
        System.out.println("College name for the first object: "+cname);
        //callind instance method
        v1.show();
        v1.display();

        System.out.println(v1.id);

        System.out.println(v1.name);

        System.out.println("*************************");

        VariableDemo03 v2=new VariableDemo03();
        System.out.println("College name for the second object: "+cname);

        v2.show();
        v2.display();

        System.out.println(v2.id);

        System.out.println(v2.name);
    }
}
