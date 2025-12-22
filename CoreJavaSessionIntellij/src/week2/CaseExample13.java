package week2;

public class CaseExample13 {
    /*Let us define a Product(CaseExample13) class and
    instantiate it.

    We will set its attributes and define its behavior using
    constructors and member functions.
    */

    String name;
    int quantity;
    double price;

    // Constructor
    public CaseExample13(String n, int q, double p) {
        name = n;
        price = p;
        quantity = q;
    }
    // Método para mostrar información
    public void show() {
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }
    public static void main(String[] args) {
        // Crear un objeto Product
        CaseExample13 p = new CaseExample13("Apple", 2, 10.50);

        // Mostrar información
        p.show();
    }
}
