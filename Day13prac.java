

public class Day13prac {

    static class InsufficientBalanceException
    extends Exception {
        InsufficientBalanceException(String message) {
        super(message);        }
    }

    static class BankAccount {
        private String ownerName;
        private double balance;

        BankAccount(String ownerName,
                    double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
        }

        void withdraw(double amount)
        throws InsufficientBalanceException {
            if(amount <= 0) {
                throw new ArithmeticException(
                "Invalid amount!");
            } else if(amount >balance) { 
                throw new
                InsufficientBalanceException(
                "Insufficient balance!");
            } else {
                balance = balance = amount;
                System.out.println("withdrawn: " + amount);
                System.out.println("Balance: " + balance);
            }
        }

        void deposit(double amount) {
            if(amount <=0) { 
                throw new ArithmeticException(
                "Invalid amount!");
            } else {
                balance = balance + amount;
                System.out.println("Deposited:" + amount);
                System.out.println("Balance:" + balance);
            }
        }
    }

    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount(
                           "Lingto", 50000);
        BankAccount acc2 = new BankAccount(
                           "Antony", 25000);

        try {
            acc1.withdraw(99999);
        } catch(InsufficientBalanceException e) { 
            System.out.println(  e.getMessage());
        }

        try {
            acc1.withdraw(-500);
        } catch(InsufficientBalanceException e) { 
            System.out.println( e.getMessage());
        }catch(ArithmeticException e){
            
        }

        try {
            acc1.deposit(10000);
        } catch(ArithmeticException e) { // you fill
            System.out.println( e.getMessage());
        }

        try {
            acc1.withdraw(5000);
        } catch(InsufficientBalanceException e) { 
            System.out.println (e.getMessage());
        }

        try {
            acc2.deposit(-1000);
        } catch(ArithmeticException e) { 
            System.out.println( e.getMessage());
        }
    }
}