// Hiding implementation details and exposing only essential functionality.


// ABSTRACT CLASS
// We define WHAT an ATM should do,
// but not necessarily HOW every operation works.

abstract class ATM {

    // Abstract method: No implementation here.
    // Subclasses MUST provide the implementation.
    abstract void withdraw(double amount);


    // Normal method: Already has an implementation.
    void checkBalance() {
        System.out.println("Displaying account balance...");
    }
}


// CONCRETE CLASS
// SBI ATM provides the actual implementation.
class SBIATM extends ATM {

    private double balance = 10000;


    // Providing implementation of abstract method.
    @Override
    void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {

            balance -= amount;

            System.out.println("Withdrawal successful!");
            System.out.println("Withdrawn: " + amount);
            System.out.println("Remaining balance: " + balance);

        } else {
            System.out.println("Invalid amount or insufficient balance!");
        }
    }
}


// MAIN CLASS
public class Abstraction {

    public static void main(String[] args) {

        // Creating an SBI ATM object.
        ATM myATM = new SBIATM();

        // User only needs to know WHAT these methods do.
        // Internal implementation is handled by SBIATM.
        myATM.checkBalance();

        myATM.withdraw(2000);
    }
}
