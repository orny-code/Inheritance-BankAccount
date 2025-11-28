package LabTask03;

public class CurrentAccount extends BankAccount {
    private double currentOverDraftLimit;
    private double maxOverDraftLimit;

    public CurrentAccount(String accountHolderName, String accountNumber, double maxOverDraftLimit) {
        super(accountHolderName,accountNumber);
        this.maxOverDraftLimit = maxOverDraftLimit;
    }
    public CurrentAccount(String accountHolderName, String accountNumber, double balance, double maxOverDraftLimit) {
        super(accountHolderName,accountNumber,balance);
        this.maxOverDraftLimit = maxOverDraftLimit;
    }

//    @Override
//    public boolean withraw(double amount){
//        if(amount <= this.getBalance()){
//            boolean withrawDone = super.withraw(amount);
//            return withrawDone;
//        } else if(amount<this.getBalance()+ this.currentOverDraftLimit){
//            boolean iswithraw = super.withraw(this.getBalance());
//            this.currentOverDraftLimit -= (amount - this.getBalance());
//            return iswithraw;
//        }
//        else{
//            return false;
//        }
//    }
//
//
//    public boolean deposit(double amount) {
//        if (amount <= 0) return true;
//
//        if (currentOverDraftLimit < maxOverDraftLimit) {
//            double needed = maxOverDraftLimit - currentOverDraftLimit;
//            if (amount <= needed) {
//                currentOverDraftLimit += amount;
//            } else {
//                currentOverDraftLimit = maxOverDraftLimit;
//                super.deposit(amount - needed);
//            }
//        } else {
//            super.deposit(amount);
//        }
//         return false;
//    }
//
//    public double getMaxOverdraftLimit() {
//        return maxOverDraftLimit;
//    }
//
//    public double getCurrentOverdraftLeft() {
//        return currentOverDraftLimit;
//    }
//

    public boolean withdraw(double amount) {
        if (currentOverDraftLimit< maxOverDraftLimit) {
            System.out.println("Withdraw denied: Fixed Deposit not matured for " + getAccountNumber());
            return false;
        }
        return super.withraw(amount);
    }

    @Override
    public boolean deposit(double amount) {
        // Deposits not allowed after FD creation
        System.out.println("Deposit denied: Cannot deposit into Fixed Deposit account after creation.");
        return false;
    }

    @Override
    public void balanceTransfer(double amount, BankAccount b) {
        // Transfer not allowed for FD as per task
        System.out.println("Transfer denied: Fixed Deposit accounts cannot transfer balance.");
    }

    public double getMaxOverdraftLimit() {
        return maxOverDraftLimit;
    }

    public double getCurrentOverDraftLimit() {
        return currentOverDraftLimit;
    }

    public void printDetails() {
        super.printDetails();
        System.out.println("Account Type: Current");
        System.out.println("Max Overdraft Limit: " + maxOverDraftLimit);
        System.out.println("Current Overdraft Left: " + currentOverDraftLimit);
    }
}
