# Java OOP – Abstraction (Revision Notes)

## 1. What is Abstraction?

**Abstraction is the process of hiding implementation details and exposing only the essential functionality to the user.**

**Real-world example: ATM**

- You can withdraw money, check balance, etc.
- You don't need to know how the ATM internally processes transactions.
- The internal implementation is hidden from you.

**Remember:** Abstraction focuses on **WHAT** an object does rather than **HOW** it does it.

## 2. How is Abstraction Achieved in Java?

Java supports abstraction mainly through:

1. **Abstract Classes**
2. **Interfaces**

For now, let's focus on abstract classes.

## 3. Abstract Class

- A class declared using the `abstract` keyword is called an abstract class.
- It cannot be instantiated directly (you cannot create its object).
- It can contain both abstract and non-abstract methods.
- It is designed to be extended by other classes.

**Example:**

```java
abstract class ATM {

    // Abstract method (no body)
    abstract void withdraw(double amount);

    // Normal method (has implementation)
    void checkBalance() {
        System.out.println("Checking balance...");
    }
}
```

## 4. Abstract Method

- A method declared without a body is called an abstract method.
- It is declared using the `abstract` keyword.
- A concrete child class must implement all inherited abstract methods.

**Example:**

```java
abstract void withdraw(double amount);
```

Notice that there is no method body `{ }`.

## 5. Complete Example – ATM System

```java
// Abstract parent class
abstract class ATM {

    // Abstract method: Defines WHAT to do
    abstract void withdraw(double amount);

    // Normal method: Already implemented
    void checkBalance() {
        System.out.println("Checking balance...");
    }
}


// Concrete child class
class SBIATM extends ATM {

    private double balance = 10000;

    // Defines HOW withdrawal happens
    @Override
    void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining balance: " + balance);
        } else {
            System.out.println("Invalid amount!");
        }
    }
}


// Main class
public class Main {

    public static void main(String[] args) {

        // Parent reference pointing to child object
        ATM myATM = new SBIATM();

        myATM.checkBalance();
        myATM.withdraw(2000);
    }
}
```

**Output:**

```text
Checking balance...
Withdrawal successful!
Remaining balance: 8000.0
```

## 6. Important Concept: Parent Reference and Child Object

Consider:

```java
ATM myATM = new SBIATM();
```

This might look unusual initially, but it is completely valid.

- `ATM` → Reference type (parent class).
- `myATM` → Reference variable.
- `new SBIATM()` → Creates the actual child-class object.

**Why is this allowed?**

Because `SBIATM extends ATM`.

An SBI ATM IS an ATM. Therefore, a parent-class reference can refer to a child-class object.

This concept is called **Upcasting**.

### Important Rules

| Statement | Valid? |
|---|---|
| `ATM a = new ATM();` | ❌ No |
| `SBIATM a = new SBIATM();` | ✅ Yes |
| `ATM a = new SBIATM();` | ✅ Yes |

- You cannot instantiate an abstract class directly.
- You can create a reference variable of an abstract class type.
- The reference can point to an object of its concrete subclass.

## 7. Runtime Polymorphism (Dynamic Method Dispatch)

Consider:

```java
ATM atm1 = new SBIATM();
ATM atm2 = new HDFCATM();

atm1.withdraw(2000);
atm2.withdraw(2000);
```

Both references have the same reference type (`ATM`), but point to different objects.

Java executes the overridden method according to the actual object type at runtime.

This is called **Runtime Polymorphism** or **Dynamic Method Dispatch**.

## 8. Abstract Class vs Concrete Class

| Abstract Class | Concrete Class |
|---|---|
| Declared using `abstract` | Normal class |
| Cannot be instantiated directly | Can be instantiated |
| Can contain abstract methods | Must implement inherited abstract methods to be concrete |
| Can contain implemented methods | Can contain implemented methods |
| Often acts as a parent class | Can act as a child class |

## 9. Encapsulation vs Abstraction

| Encapsulation | Abstraction |
|---|---|
| Protects internal data | Hides implementation complexity |
| Achieved using access modifiers and class design | Achieved using abstract classes and interfaces |
| Focuses on HOW data is protected | Focuses on WHAT functionality is exposed |

## Quick Revision – Remember These Points

1. Abstraction = Hiding implementation details and exposing essential functionality.
2. Java achieves abstraction using abstract classes and interfaces.
3. Abstract classes use the `abstract` keyword.
4. Abstract methods have no implementation body.
5. Abstract classes can contain both abstract and normal methods.
6. Abstract classes cannot be instantiated directly.
7. Concrete child classes must implement inherited abstract methods.
8. Parent reference can point to a child object (Upcasting).
9. Overridden methods execute according to the actual object type at runtime (Runtime Polymorphism).

### The Most Important Mental Model

- **Abstract class** → Defines WHAT should happen.
- **Concrete class** → Defines HOW it happens.
- **Main method** → Creates the concrete object and uses its functionality.

---

**Abstraction revision complete.**