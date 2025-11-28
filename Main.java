package LabTask03;

public class Main {
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount("Arin", "SA-1001", 15000, 5.0, 5);
        CurrentAccount c = new CurrentAccount("Orny", "CA-2001", 5000, 3000);
        FixedDepositAccount fd = new FixedDepositAccount("Jannat", "FD-3001", 50000, 7.0, 12);

        System.out.println("=== Initial Account Details ===");
        s.printDetails();
        System.out.println();
        c.printDetails();
        System.out.println();
        fd.printDetails();
        System.out.println();

        System.out.println("\n=== Savings Withdrawals ===");
        s.withraw(2000);
        s.withraw(1000);
        s.withraw(500);
        s.withraw(500);
        s.withraw(300);
        s.withraw(100);


        System.out.println("\n=== Current Account Overdraft Example ===");
        c.withraw(7000);
        c.printDetails();
        System.out.println("Overdraft left: " + c.getCurrentOverDraftLimit());


        System.out.println("\n=== Deposit into Current Account ===");
        c.deposit(4000);
        c.printDetails();
        System.out.println("Overdraft left: " + c.getCurrentOverDraftLimit());


        System.out.println("\n=== Fixed Deposit Withdrawal Attempt (before maturity) ===");
        fd.withraw(10000);


        fd.setCurrentMaturityPeriod(12); // matured
        System.out.println("\nFixed deposit matured.");
        System.out.println("Maturity amount (approx): " + fd.calculateMaturityAmount());
        fd.withraw(10000);
        fd.printDetails();


        System.out.println("\n=== Transfer from Savings to Current ===");
        s.balanceTransfer(3000, c);
        s.printDetails();
        c.printDetails();


        System.out.println("\n=== Transfer from FD (should be denied) ===");
        fd.balanceTransfer(1000, s);
    }
}
