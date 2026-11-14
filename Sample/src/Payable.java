import java.util.ArrayList;
import java.util.List;

interface Payable {
    String getTransactionID();
    double getAmount();
    boolean validatePayment();
    double calculateProcessingFee();

    default void processTransaction() {
        if (validatePayment()) {
            double total = getAmount() + calculateProcessingFee();
            IO.println("============================================");
            IO.println("Transaction ID: " + this.getTransactionID());
            IO.println("Amount: " + this.getAmount());
            IO.println("Processing Fee: " + calculateProcessingFee());
            IO.println("Total Amount: " + total);
        } else {
            IO.println("============================================");
            System.out.println("Transaction " +  this.getTransactionID() + " FAILED: Invalid Payment Details");
        }
        IO.println("============================================");
        System.out.println();
    }
}

interface rewardable {
    double calculateRewardPoints();
}

class CreditCardPayment implements Payable,rewardable {
    private String transactionID;
    private double amount;
    private String cardNumber;
    private String cvv;

    public CreditCardPayment(String transactionID, double amount, String cardNumber, String cvv) {
        this.transactionID = transactionID;
        this.amount = amount;
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public String getTransactionID() {
        return transactionID;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public boolean validatePayment() {
        return cardNumber.length() == 16 && cvv.length() == 3;
    }

    @Override
    public double calculateProcessingFee() {
        return amount * 0.025;
    }

    @Override
    public double calculateRewardPoints() {
        return Math.floor(amount/100.0);
    }
}

class DigitalWalletPayment implements Payable {
    private String transactionID;
    private double amount;
    private String walletID;
    private double walletBalance;

    public DigitalWalletPayment(String transactionID, double amount, String walletID, double walletBalance) {
        this.transactionID = transactionID;
        this.amount = amount;
        this.walletID = walletID;
        this.walletBalance = walletBalance;
    }

    @Override
    public String getTransactionID() {
        return transactionID;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public boolean validatePayment() {
        return walletBalance >= amount + calculateProcessingFee();
    }

    @Override
    public double calculateProcessingFee() {
        if (amount > 1000) {
            return 15;
        } else {
            return 0;
        }
    }
}

class CheckoutSystem{
    void main(){
        List<Payable> payments = new ArrayList<>();
        payments.add(new CreditCardPayment("#001", 5000, "1234567890123456", "123"));
        payments.add(new DigitalWalletPayment("#002", 5000, "12345", 10000));
        payments.add(new DigitalWalletPayment("#003", 5000, "12345", 0));

        for (Payable pm : payments) {
            pm.processTransaction();
        }
    }
}