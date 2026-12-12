//  The idea is simple: Keep data private and allow access to it through public methods.

class BankAccount {

    // PRIVATE DATA: Cannot be accessed directly
    // from outside this class.
    private double balance = 5000;


    // PUBLIC METHOD: Allows controlled access
    // to the private balance.
    public double getBalance() {
        return balance;
    }


    // PUBLIC METHOD: Allows controlled modification
    // of the private balance.
    public void deposit(double amount) {

        // Validation protects the internal data.
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
}


public class Encapsulation {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        // Accessing balance through a public method.
        System.out.println("Initial Balance: " + account.getBalance());

        // Modifying balance through a public method.
        account.deposit(2000);

        System.out.println("Updated Balance: " + account.getBalance());


        // NOT ALLOWED: Direct access to private data.
        // account.balance = -10000;
    }
}
