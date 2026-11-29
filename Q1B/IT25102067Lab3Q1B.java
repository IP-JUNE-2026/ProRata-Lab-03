import java.util.Scanner;

public class IT25102067Lab3Q1B {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
		// User Inputs
        System.out.print("Enter the price of 1kg of rice: ");
        double price = input.nextDouble();

        System.out.print("Enter the number of kilograms you want to buy: ");
        double kilograms = input.nextDouble();
        
		// Calculate Total Amount
        double totalAmount = price * kilograms;

        // Calculate Final Amount
		double discount = totalAmount * 10/100;
		
		double finalAmount = totalAmount - discount;
		
		// Display result
        System.out.println("The total amount with 10% discount: " + finalAmount);
    }
}