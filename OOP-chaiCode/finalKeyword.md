# Java `final` Keyword (Revision Notes)

The `final` keyword in Java is used to **restrict modification**.

It can be applied to:

1. Variables
2. Methods
3. Classes

## 1. `final` Variable

A `final` variable can be assigned only once. After initialization, its value cannot be reassigned.

```java
public class Employee {

    final int employeeId = 101;

    void display() {
        System.out.println(employeeId);

        // employeeId = 102; // ERROR: cannot reassign a final variable
    }

    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.display();
    }
}
```

### Final Variable Without Immediate Initialization

You can initialize a final variable later, but it must be initialized before the constructor finishes.

```java
public class Employee {

    final int employeeId;

    Employee(int id) {
        employeeId = id;
    }

    public static void main(String[] args) {
        Employee emp = new Employee(101);
        System.out.println(emp.employeeId);
    }
}
```

### Types of Final Variables

| Type | Meaning |
|---|---|
| Final local variable | Can be assigned only once inside a method/block |
| Final instance variable | Each object gets its own final value |
| Static final variable | One class-level constant shared by the class |

**Example: `static final` constant**

```java
public class Company {

    static final String COMPANY_NAME = "TechSolutions";
    static final double TAX_RATE = 0.18;

    public static void main(String[] args) {
        System.out.println(COMPANY_NAME);
        System.out.println(TAX_RATE);

        // TAX_RATE = 0.20; // ERROR
    }
}
```

**Naming convention:** Constants are generally written in uppercase with underscores.

### Important: `final` with Objects

When an object reference is final, you cannot make it point to another object. However, you can still modify the object's internal state if its fields allow it.

```java
class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }
}

public class Main {
    public static void main(String[] args) {

        final Employee emp = new Employee("Aayush");

        emp.name = "Rahul"; // VALID: modifying object state

        // emp = new Employee("John"); // ERROR: changing reference

        System.out.println(emp.name);
    }
}
```

**Remember:**

- `final` reference → Cannot be reassigned.
- Object itself → May still be mutable.

## 2. `final` Method

A final method **cannot be overridden** by a child class.

This is useful when the parent class wants to ensure that a particular method's implementation remains unchanged.

```java
class Employee {

    final void companyPolicy() {
        System.out.println("Every employee must follow company policies.");
    }
}

class Developer extends Employee {

    // ERROR: Cannot override a final method
    /*
    @Override
    void companyPolicy() {
        System.out.println("Developer's custom policy");
    }
    */

    void writeCode() {
        System.out.println("Developer is writing code.");
    }
}

public class Main {
    public static void main(String[] args) {

        Developer dev = new Developer();

        dev.companyPolicy(); // Inherited final method
        dev.writeCode();
    }
}
```

**Important points:**

- A final method can be inherited.
- It can be called by child classes.
- It cannot be overridden.
- It can be overloaded with a different parameter list.

## 3. `final` Class

A final class **cannot be extended (inherited)** by another class.

This is useful when you don't want other classes to change or extend a class's behavior through inheritance.

```java
final class PaymentService {

    void processPayment() {
        System.out.println("Payment processed successfully.");
    }
}

// ERROR: Cannot inherit from a final class
/*
class CustomPaymentService extends PaymentService {
}
*/

public class Main {
    public static void main(String[] args) {

        PaymentService payment = new PaymentService();
        payment.processPayment();
    }
}
```

**Real-world example:** Java's `String` class is final, so you cannot create a subclass of `String`.

## 4. Difference Between Final Variable, Method and Class

| Usage | Restriction |
|---|---|
| `final` variable | Cannot be reassigned |
| `final` method | Cannot be overridden |
| `final` class | Cannot be inherited |

## 5. `final` vs `finally` vs `finalize()`

These three look similar but have different purposes.

| Keyword | Purpose |
|---|---|
| `final` | Restricts modification, overriding and inheritance |
| `finally` | Block used with exception handling; generally executes whether an exception occurs or not |
| `finalize()` | Old garbage-collection-related method; deprecated and should not be used |

## 6. Quick Revision

```java
final int MAX_USERS = 100;  // Cannot reassign

final void login() {        // Cannot override
    System.out.println("Login");
}

final class Security {      // Cannot extend
}
```

**Remember these three rules:**

- `final variable` → Value/reference cannot be reassigned.
- `final method` → Child class cannot override it.
- `final class` → No class can inherit from it.

**Connection with OOP:** `final` is particularly important in inheritance and polymorphism because it lets you restrict what child classes can change.