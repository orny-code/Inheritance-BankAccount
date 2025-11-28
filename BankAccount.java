package LabTask03;

public class BankAccount {
    private String accountHolderName;
    private String accountNumber;
    private double balance;

    public BankAccount(String accountHolderName,String accountNumber){
        this(accountHolderName,accountNumber, 0);
//        this.accountHolderName=accountHolderName;
//        this.accountNumber = accountNumber;
//        this.balance=0;
    }

    public BankAccount(String accountHolderName,String accountNumber, double balance){
        this.accountHolderName=accountHolderName;
        this.accountNumber=accountNumber;
        this.balance=balance;
    }

    public double getBalance() {
        return this.balance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName(){
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName){
        this.accountHolderName=accountHolderName;
    }

    public boolean withraw(double amount){
        if(amount>0 && amount<=this.balance){
            this.balance -=amount;
            System.out.println(amount + " withdrawn from " + accountNumber);
            return true;
        }
        System.out.println("Withdraw failed for " + accountNumber + " (insufficient or invalid amount)");
        return false;
    }

    public boolean deposit(double amount){
        if(amount>0){
            this.balance +=amount;
            System.out.println(amount + " deposited to " + accountNumber);
            return true;
        }
        System.out.println("Deposit failed for " + accountNumber + " (invalid amount)");
        return false;
    }

    public void balanceTransfer(double amount, BankAccount b) {
        if (balance >= amount) {
            this.balance = this.balance - amount;
            b.balance += amount;
//            System.out.println("Transfer Successful!");
            System.out.println("Transfer successful: " + amount + " from " + this.accountNumber + " to " + b.getAccountNumber());
        } else {
              System.out.println("Insufficient balance! Transfer failed from " + this.accountNumber);
        }
    }
    public void printDetails() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
    public void printBalance() {
        System.out.println("Balance of " + accountNumber + " : " + balance);
    }
}
