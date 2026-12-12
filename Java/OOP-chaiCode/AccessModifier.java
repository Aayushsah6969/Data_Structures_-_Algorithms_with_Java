
class BankAccount {

    // ==========================================
    // 1. PUBLIC ACCESS MODIFIER
    // ==========================================

    // Accessible from anywhere in the program.
    public String accountHolder;


    // ==========================================
    // 2. PRIVATE ACCESS MODIFIER
    // ==========================================

    // Accessible ONLY inside this BankAccount class.
    // Other classes cannot directly access this field.
    private double balance;


    // ==========================================
    // 3. PROTECTED ACCESS MODIFIER
    // ==========================================

    // Accessible within the same package.
    // Also accessible by subclasses in other packages.
    protected String accountType;


    // ==========================================
    // 4. DEFAULT ACCESS MODIFIER
    // ==========================================

    // No access modifier is specified here.
    // Accessible only within the same package.
    String branchName;


    // Constructor
    public BankAccount(String holder, double initialBalance) {
        accountHolder = holder;
        balance = initialBalance;
        accountType = "Savings";
        branchName = "Bhubaneswar";
    }


    // Public method to access private balance.
    // This is an example of controlled access.
    public void showBalance() {
        System.out.println("Balance: " + balance);
    }


    // Public method to modify private balance.
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
        }
    }
}


// Another class in the SAME package.
class BankEmployee {

    public void accessAccount() {

        BankAccount account = new BankAccount("Aayush", 5000);

        // PUBLIC: Allowed
        System.out.println(account.accountHolder);

        // PRIVATE: NOT allowed
        // System.out.println(account.balance);

        // PROTECTED: Allowed (same package)
        System.out.println(account.accountType);

        // DEFAULT: Allowed (same package)
        System.out.println(account.branchName);

        // PRIVATE balance can be accessed through
        // the public method provided by BankAccount.
        account.showBalance();
    }
}


// Main class
public class AccessModifier {

    public static void main(String[] args) {

        BankAccount account =
            new BankAccount("Aayush", 10000);

        // PUBLIC: Allowed
        System.out.println(account.accountHolder);

        // PRIVATE: Not allowed
        // System.out.println(account.balance);

        // PROTECTED: Allowed because Main is
        // in the same package.
        System.out.println(account.accountType);

        // DEFAULT: Allowed because Main is
        // in the same package.
        System.out.println(account.branchName);


        // Accessing private data through public methods.
        account.showBalance();

        account.deposit(2000);

        account.showBalance();
    }
}
