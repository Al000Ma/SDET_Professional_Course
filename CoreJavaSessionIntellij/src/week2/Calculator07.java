package week2;

public class Calculator07 {

    public int add(int a, int b){

        return a+b;
    }

    public int sub (int a, int b){

        return a-b;
    }

    public int mul(int a, int b){

        return a*b;
    }

    public int div(int a, int b){

        return a/b;
    }

    public static void main(String[] args) {
        Calculator07 c1=new Calculator07();

        int ad=c1.add(100, 10);
        System.out.println("Addition is: " + ad);
        int su=c1.sub(100, 10);
        System.out.println("Subtraction is: " + su);
        int mu=c1.mul(100, 10);
        System.out.println("Multiplication is: " + mu);
        int di=c1.div(100, 10);
        System.out.println("Division is: " + di);
    }

}
