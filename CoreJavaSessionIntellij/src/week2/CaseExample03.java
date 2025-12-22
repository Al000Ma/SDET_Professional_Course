package week2;

public class CaseExample03 {
    //This time, she has to generate invoice for Alex who has  bought three items from
    //the store in specific quantities,  with the prices as below:
    /*Items     Price      Quantity bought
      Item A    200         3 units         600
      Item B    80          5 units         400
      Item C    150         2 units         300      /1300
     */
    //She needs to give the 15% discount on all items as there is a sale on. Also, she
    //needs to add 2% service tax in the bill.
    public static void main(String[] args) {

    double priceA = 200;
    int quantityA = 3;

    double priceB = 80;
    int quantityB = 5;

    double priceC = 150;
    int quantityC = 2;

    double subtotal = priceA*quantityA + priceB*quantityB + priceC*quantityC;

    double totalwithdiscount = subtotal*0.85; //discount 15%

    double finalTotal = totalwithdiscount*1.02;//service tax 2%

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Subtotal after discount: "+ totalwithdiscount);
        System.out.println("Total with service tax: "+finalTotal);

    }
}
