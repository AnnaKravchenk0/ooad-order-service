package ua.edu.ucu.apps.orders.payment;

/** Accept a 16-digit card number (spaces allowed) that passes the Luhn check; count what was charged. */
public class CreditCardPaymentStrategy implements Payment {
    private final boolean valid;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.valid = isValidCard(cardNumber);
    }

    private static boolean isValidCard(String cardNumber) {
        if (cardNumber == null) {
            return false;
        }
        String digits = cardNumber.replace(" ", "");
        if (digits.length() != 16) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < 16; i++) {
            char c = digits.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
            int d = c - '0';
            if (i % 2 == 0) {
                d *= 2;
                if (d > 9) {
                    d -= 9;
                }
            }
            sum += d;
        }
        return sum % 10 == 0;
    }

    @Override
    public boolean pay(double amount) {
        if (!valid || amount <= 0) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }
}
