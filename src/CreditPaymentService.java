public class CreditPaymentService {
    public double calculate(int loanAmount, double interestRate, int months) {
        double monthRate = interestRate/12/100;
        double pow = Math.pow((1 + monthRate), months);
        return loanAmount * ((monthRate * pow) / (pow - 1));
    }
}
