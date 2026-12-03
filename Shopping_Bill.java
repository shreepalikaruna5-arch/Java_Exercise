/**
 * 23. **Shopping Bill**

    Ask the user to enter:
    - Product name
    - Quantity
    - Price per item

    Calculate the total price, discount (10%), and final amount.
 */
import java.util.Scanner;
class Shopping_Bill{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter product name: ");
        String productName = sc.nextLine();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter price per item: ");
        double pricePerItem = sc.nextDouble();

        double totalAmount = quantity * pricePerItem;
        double discount = totalAmount * 0.1;
        double finalAmount = totalAmount - discount;

        System.out.println("Product Name: " + productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price per Item: Rs." + pricePerItem);
        System.out.println("Total Amount: Rs." + totalAmount);
        System.out.println("Discount (10%): Rs." + discount);
        System.out.println("Final Amount: Rs." + finalAmount);
    }
}