import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int itemPrice = 0;
        double shippingCost = itemPrice * .2;
        double totalPrice = 0;

        System.out.println("Enter the price of your item: ");
        itemPrice = in.nextInt();

        if(itemPrice >= 100)
        {
            shippingCost = 0;
        }
        else
        {
            shippingCost = itemPrice * .02;
        }
        totalPrice = itemPrice + shippingCost;

        System.out.println("Your shipping cost is " + shippingCost + " and your total price is " + totalPrice);
    }
}