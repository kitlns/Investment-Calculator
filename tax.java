import java.util.Scanner;

public class TaxCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your income: ");
        double income = scanner.nextDouble();
        double tax;

        if (income < 10000) {
            tax = 0;
            // Income < 10,000 -> No tax
        } else {
            if (income <= 30000) {
                tax = income * 0.10;
                // 10,000 - 30,000 -> 10% tax
            } else {
                if (income <= 50000) {
                    tax = income * 0.20;
                    // 30,001 - 50,000 -> 20% tax
                } else {
                    tax = income * 0.30;
                    // Above 50,000 -> 30% tax
                }
            }
        }
        System.out.printf("Your tax is: %.2f\n", tax);
    }
}
