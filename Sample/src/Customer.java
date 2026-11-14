abstract class Customer {
    private String customerName;
    private int accountNumber;

    public Customer(String customerName, int accountNumber) {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    abstract double calculateBill();

    public void displayCustomer() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Total Sales Rate ($): " + calculateBill());
    }
}

class ResidentialCustomer extends Customer {
    private double kwhConsumed;
    private double ratePerKwh;

    public ResidentialCustomer(String customerName, int accountNumber, double kwhConsumed, double ratePerKwh) {
        super(customerName, accountNumber);
        this.kwhConsumed = kwhConsumed;
        this.ratePerKwh = ratePerKwh;
    }

    @Override
    double calculateBill() {
        return  kwhConsumed * ratePerKwh;
    }
}

class CommercialCustomer extends Customer {
    private double kwhConsumed;
    private double ratePerKwh;
    private double serviceFee;

    public CommercialCustomer(String customerName, int accountNumber, double kwhConsumed, double ratePerKwh, double serviceFee) {
        super(customerName, accountNumber);
        this.kwhConsumed = kwhConsumed;
        this.ratePerKwh = ratePerKwh;
        this.serviceFee = serviceFee;
    }

    @Override
    double calculateBill() {
        return  (kwhConsumed * ratePerKwh) + serviceFee;
    }
}

class IndustrialCustomer extends Customer {
    private double kwhConsumed;
    private double ratePerKwh;
    private double demandCharge;
    private double discountRate;

    public IndustrialCustomer(String customerName, int accountNumber, double kwhConsumed, double ratePerKwh, double demandCharge, double discountRate) {
        super(customerName, accountNumber);
        this.kwhConsumed = kwhConsumed;
        this.ratePerKwh = ratePerKwh;
        this.demandCharge = demandCharge;
        this.discountRate = discountRate;
    }

    @Override
    double calculateBill() {
        double subtotal = (kwhConsumed * ratePerKwh)  + demandCharge;
        double discount = subtotal * discountRate;
        return subtotal - discount;
    }
}

class Test {
    void main () {
        Customer res = new ResidentialCustomer("Maria Santos", 1001, 250, 12.00);
        Customer com = new CommercialCustomer("Fresh Mart", 2001, 1200, 10.50, 500);
        Customer Indu = new IndustrialCustomer("SteelWorks Inc.", 3001, 15000, 8.00, 20000, 0.10);

        res.displayCustomer();
        com.displayCustomer();
        Indu.displayCustomer();
    }
}