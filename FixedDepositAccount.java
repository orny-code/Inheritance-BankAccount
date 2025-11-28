package LabTask03;

public class  FixedDepositAccount extends BankAccount{
    private double interestRate;
    private int maturityPeriod;
    private int currentPeriod;

    // Constructor
    public FixedDepositAccount(String accountHolderName, String accountNumber,
                               double balance, double interestRate, int maturityPeriod) {
        super(accountHolderName, accountNumber, balance);
        this.interestRate = interestRate;
        this.maturityPeriod = maturityPeriod;
        this.currentPeriod = 0;
    }

    public double calculateMaturityAmount() {
        return getBalance() + (getBalance() * interestRate);
    }

    public void setCurrentMaturityPeriod(int currentPeriod) {
        this.currentPeriod = currentPeriod;
    }

    // Withdraw only after maturity
    @Override
    public boolean withraw(double amount) {
        if (currentPeriod < maturityPeriod){
            System.out.println("Withdraw denied: Fixed Deposit not matured for " + getAccountNumber());
            return false;
        }
        return super.withraw(amount);
    }

    // Deposit not allowed
    @Override
    public boolean deposit(double amount) {
        System.out.println("Deposit denied: Cannot deposit into Fixed Deposit account after creation.");
        return false;
    }

    // Transfer not allowed
    @Override
    public void balanceTransfer(double amount, BankAccount b) {
        System.out.println("Transfer denied: Fixed Deposit accounts cannot transfer balance.");
    }
    public void printDetails() {
        super.printDetails();
        System.out.println("Account Type: Fixed Deposit");
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Maturity Period: " + maturityPeriod);
        System.out.println("Current Period: " + currentPeriod);
        System.out.println("Maturity Amount: " + calculateMaturityAmount());
    }
}
