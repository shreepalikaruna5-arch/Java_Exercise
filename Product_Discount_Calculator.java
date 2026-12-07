/**
 * 30. **Product Discount Calculator**

    Accept the original price and discount percentage. Calculate the discount amount and final selling price.
 */
import java.util.Scanner;
class Product_Discount_Calculator{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the original price: ");
        double original_price = sc.nextDouble();
        System.out.print("Enter the discount percentage: ");
        double discount_percentage = sc.nextDouble();
        double discount_amount= original_price * (discount_percentage/100);
        double final_selling_price = original_price - discount_amount;
        System.out.println("Discount amount: "+ discount_amount);
        System.out.println("Final selling price: " + final_selling_price);
    }
}