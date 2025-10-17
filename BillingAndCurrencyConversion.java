import java.util.Scanner;
public class BillingAndCurrencyConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Quantity (byte): ");
        byte quantity = sc.nextByte();
        System.out.print("Enter Unit Price (int): ");
        int unitPrice = sc.nextInt();
        System.out.print("Enter Tax Rate (in decimal, e.g., 0.18 for 18%): ");
        float taxRate = sc.nextFloat();
        int baseAmount = quantity * unitPrice;
        float taxAmount = baseAmount * taxRate;
        double totalAmount = baseAmount + taxAmount;
        System.out.println("\n----------- Billing Summary -----------");
        System.out.println("Quantity (byte): " + quantity);
        System.out.println("Unit Price (int): Rs." + unitPrice);
        System.out.println("Base Amount (int): Rs." + baseAmount);
        System.out.println("Tax Rate (float): " + taxRate);
        System.out.println("Tax Amount (float): Rs." + taxAmount);
        System.out.println("Total Amount to Pay (double): Rs." + totalAmount);
        System.out.print("\nEnter Payment in USD for the above total: ");
        double paymentUSD = sc.nextDouble();
        System.out.print("Enter USD to INR Conversion Rate (float): ");
        float conversionRate = sc.nextFloat();
        // Explicit type conversion from double to float
        float convertedINR = (float)(paymentUSD * conversionRate);
        System.out.println("\n----------- USD to INR Conversion -----------");
        System.out.println("Amount Paid in USD: $" + paymentUSD);
        System.out.println("Conversion Rate: " + conversionRate);
        System.out.println("Converted Amount in INR: Rs." + convertedINR);
        if (convertedINR >= totalAmount) {
            System.out.println("Payment is sufficient.");
            double change = convertedINR - totalAmount;
            System.out.printf("Change to return: Rs.%.2f%n", change);
        } else {
            System.out.println("Payment is insufficient.");
            double shortage = totalAmount - convertedINR;
            System.out.printf("Remaining amount to be paid: Rs.%.2f%n", shortage);
        }
sc.close();
    }
}
