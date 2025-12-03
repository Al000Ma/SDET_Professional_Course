package week3_03_OOP_Encapsulation01;

public class AmazonLoginTest02 {
    public static void main(String[] args) {
        LoginPage02 sarang=new LoginPage02();
        sarang.setUsername("Sarang123");
        sarang.setPassword("test123");
        sarang.doLogin(sarang.getUsername(), sarang.getPassword());

        System.out.println("********************************************");
        LoginPage02 tom=new LoginPage02();
        tom.setUsername("Tom12");
        tom.setPassword("test122");
        tom.doLogin(tom.getUsername(), tom.getPassword());
    }
}
