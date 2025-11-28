package LabTask03;

    public class SavingsAccount extends BankAccount {
        private double interestRate;
        private int withrawLimit;
        private int withrawThisMonth;

        public SavingsAccount(String accountHolderName, String  accountNumber, double balance, double interestRate, int withrawLimit ){
            super(accountHolderName,accountNumber,balance);
            this.interestRate=interestRate;
            this.withrawLimit=withrawLimit;
            this.withrawThisMonth=0;
        }

        public double calculateInterest() {
            return getBalance() * (interestRate / 100);
        }

        @Override
        public boolean withraw(double amount) {
            if(this.withrawThisMonth >= this.withrawLimit){
                System.out.println("Withdraw denied: monthly withdraw limit reached for " + this.getAccountNumber());
                return false;
            }
                boolean withrawDone = super.withraw(amount);
                if(withrawDone)
                {
//                    this.withrawThisMonth += 1;
//                    return withrawDone;
                    this.withrawThisMonth++;
                    System.out.println("Withdraw count this month: " +withrawThisMonth + "/" +withrawLimit);
                }
            return true;
        }

        public void resetWithdrawCount() {
            this.withrawThisMonth = 0;
        }

        // Getters for reporting
        public int getWithdrawThisMonth() {
            return withrawThisMonth;
        }

        public int getWithdrawLimit() {
            return withrawLimit;
        }

//        public boolean deposit(double amount) {
//            boolean isDeposited= super.deposit(amount);
//            return isDeposited;
//        }
        public void printDetails() {
            super.printDetails();
            System.out.println("Account Type: Savings");
            System.out.println("Interest Rate: " + interestRate);
            System.out.println("Withdraw Limit: " + withrawLimit);

        }
    }

