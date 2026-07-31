import java.util.Scanner;

public class IncomeTax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your filing status (0-single filer, 1-married filing jointly, 2-married filing separately, 3-head of household): ");
        int status = input.nextInt();

        System.out.print("Enter your taxable income: ");
        double income = input.nextDouble();

        double tax = computeTax(status, income);
        System.out.printf("Your tax is: $%.2f", tax);
    }

    public static double computeTax(int status, double income) {
        double tax = 0;

        switch (status) {
            case 0: // Single filers
                if (income <= 8350)
                    tax = income * 0.10;
                else if (income <= 33950)
                    tax = 8350 * 0.10 + (income - 8350) * 0.15;
                else if (income <= 82250)
                    tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (income - 33950) * 0.25;
                else if (income <= 171550)
                    tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 + (income - 82250) * 0.28;
                else if (income <= 372950)
                    tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 + (171550 - 82250) * 0.28 + (income - 171550) * 0.33;
                else
                    tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 + (171550 - 82250) * 0.28 + (372950 - 171550) * 0.33 + (income - 372950) * 0.35;
                break;
            case 1: // Married filing jointly
                // Add your tax brackets and calculations for married filing jointly
                break;
            case 2: // Married filing separately
                // Add your tax brackets and calculations for married filing separately
                break;
            case 3: // Head of household
                // Add your tax brackets and calculations for head of household
                break;
            default:
                System.out.println("Error: invalid status");
                break;
        }

        return tax;
    }
}
