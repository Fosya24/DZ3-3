import java.util.Scanner;

public class Main {
    public static final String TITLE = "Ежемесячный платеж составит: ";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CreditPaymentService service = new CreditPaymentService();

        int loanAmount = 1000000;
        double interestRate = 9.99;
        int loanTermYears;

        System.out.print("Введите колличество лет: ");
        loanTermYears = scanner.nextInt();
        System.out.println(TITLE + (int) service.calculate(loanAmount, interestRate, loanTermYears * 12) + "руб");
    }
}