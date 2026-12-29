import java.util.Scanner;

public class main {
    public static void main(String args[]) {

        Scanner scanner = new Scanner(System.in);
        double principal;
        double rate;
        int timeCompound;
        int years;
        double amount;

        System.out.print("Enter the Principal amount: ");
        principal = scanner.nextDouble();

        System.out.println("Enter the interest rate: ");
        rate = scanner.nextDouble() / 100;
        
        System.out.println("Enter the # of times compounded per year: ");
        timeCompound = scanner.nextInt();

        System.out.println("Enter the # of years: ");
        years = scanner.nextInt();

        amount = principal * Math.pow( 1 + rate / timeCompound, timeCompound * years);
        System.out.printf("The amount after %d years is: %.2f", years, amount);
        scanner.close();

    }
}
