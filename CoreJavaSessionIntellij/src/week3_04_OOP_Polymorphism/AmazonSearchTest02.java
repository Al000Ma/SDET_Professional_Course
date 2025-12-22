package week3_04_OOP_Polymorphism;

public class AmazonSearchTest02 {
    public static void main(String[] args) {
        AmazonSearch02 a=new AmazonSearch02();
        a.search("Iphone 15");
        a.search("bag", 30000);
        a.search(8000);
        a.search("laptop");
    }
}
