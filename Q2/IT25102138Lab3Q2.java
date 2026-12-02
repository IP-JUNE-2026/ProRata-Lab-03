import java.util.Scanner;

public class IT25102138Lab3Q2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
		
        // User Inputs
        System.out.print("Enter the monthly salary: ");
        double monthlySalary = input.nextDouble();

        System.out.print("Enter the number of OT hours: ");
        double otHours = input.nextDouble();

        System.out.print("Enter the OT hourly rate: ");
        double otHourlyRate = input.nextDouble();
        
		// Calculate Total Salary
        double otAmount = otHours * otHourlyRate;

        double totalSalary = monthlySalary + otAmount;

        // Display Result
        System.out.println("The total salary including OT is: " + totalSalary);
    }
}