import java.util.Scanner;

class Investment {
    private double principal;
    private double annualInterestRate;
    private int time;

    public Investment(double principal, double annualInterestRate, int time) {
        this.principal = principal;
        this.annualInterestRate = annualInterestRate;
        this.time = time;
    }

    public double calculateFutureValue(int compoundFrequency) {
        double ratePerPeriod = annualInterestRate / compoundFrequency;
        int totalPeriods = time * compoundFrequency;
        return principal * Math.pow(1 + ratePerPeriod, totalPeriods);
    }

    public void displayFutureValues() {
        System.out.println("\nFuture Value Calculations:");
        System.out.printf("Monthly: %.2f\n", calculateFutureValue(12));
        System.out.printf("Quarterly: %.2f\n", calculateFutureValue(4));
        System.out.printf("Semiannually: %.2f\n", calculateFutureValue(2));
        System.out.printf("Yearly: %.2f\n", calculateFutureValue(1));
    }
}

public class InvestmentCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the principal amount of investment: ");
        double principal = scanner.nextDouble();

        System.out.print("Enter the annual interest rate (e.g., 0.05 for 5%): ");
        double annualInterestRate = scanner.nextDouble();

        System.out.print("Enter the period or time in years: ");
        int time = scanner.nextInt();

        Investment investment = new Investment(principal, annualInterestRate, time);
        investment.displayFutureValues();
    }
}
