# Java OOP – Polymorphism (Revision Notes)

## 1. What is Polymorphism?

**Polymorphism means "many forms".**

In Java, polymorphism allows the same method name or reference to behave differently depending on the situation.

Think about a real-world payment system:

A customer can make payments using:

- UPI
- Credit Card
- Net Banking

The operation is the same: `makePayment()`.

But the actual implementation differs depending on the payment method.

That's polymorphism!

## 2. Types of Polymorphism in Java

Java supports two major types:

1. **Compile-Time Polymorphism (Static Binding)**
2. **Runtime Polymorphism (Dynamic Binding)**

### Polymorphism

**1. Compile-Time Polymorphism**
- Method Overloading
- Method selection happens at compile time.

**2. Runtime Polymorphism**
- Method Overriding
- Overridden method selection happens at runtime.

## 3. Compile-Time Polymorphism (Method Overloading)

**Method overloading** means defining multiple methods with the same name but different parameter lists within a class (or inherited method context).

Java decides which method to execute based on the arguments provided.

### Coding Example – Payment System

```java
class Payment {

    // Payment using UPI
    void makePayment(String upiId) {
        System.out.println("Paid using UPI: " + upiId);
    }

    // Payment using Card
    void makePayment(long cardNumber, int cvv) {
        System.out.println("Paid using Credit Card");
    }

    // Payment using Net Banking
    void makePayment(String username, String password,
                     double amount) {
        System.out.println("Paid using Net Banking: " + amount);
    }
}

public class Main {

    public static void main(String[] args) {

        Payment payment = new Payment();

        payment.makePayment("aayush@upi");

        payment.makePayment(1234567890123456L, 123);

        payment.makePayment("aayush123", "pass123", 5000);
    }
}
```

**Output:**

```text
Paid using UPI: aayush@upi
Paid using Credit Card
Paid using Net Banking: 5000.0
```

### Important Points About Overloading

- Same method name.
- Different parameter lists.
- Parameters can differ in number, data type, or order.
- Return type alone cannot distinguish overloaded methods.
- Inheritance is not required.
- Method selection happens at compile time.

For example, these are valid overloads:

```java
void calculate(int a);
void calculate(double a);
void calculate(int a, int b);
void calculate(double a, int b);
```

But this is NOT valid:

```java
int calculate(int a);
double calculate(int a);  // Compilation error
```

The only difference is the return type, which is insufficient for overloading.

## 4. Runtime Polymorphism (Method Overriding)

**Method overriding** occurs when a child class provides its own implementation of a method already defined in its parent class.

Java determines which overridden method to execute based on the actual object type at runtime.

### Coding Example – Payment System

```java
// Parent class
class Payment {

    void makePayment(double amount) {
        System.out.println("Processing generic payment: " + amount);
    }
}


// Child class 1
class UPI extends Payment {

    @Override
    void makePayment(double amount) {
        System.out.println("UPI payment: " + amount);
    }
}


// Child class 2
class CreditCard extends Payment {

    @Override
    void makePayment(double amount) {
        System.out.println("Credit Card payment: " + amount);
    }
}


// Main class
public class Main {

    public static void main(String[] args) {

        // Parent reference, child objects
        Payment p1 = new UPI();
        Payment p2 = new CreditCard();

        p1.makePayment(2000);
        p2.makePayment(5000);
    }
}
```

**Output:**

```text
UPI payment: 2000.0
Credit Card payment: 5000.0
```

### What's Happening Here?

Look carefully at these statements:

```java
Payment p1 = new UPI();
Payment p2 = new CreditCard();
```

- Both reference variables have the same type: `Payment`.
- But they point to different actual objects.
- When `makePayment()` is called, Java executes the implementation belonging to the actual object.

This is called:

- Runtime Polymorphism
- Dynamic Method Dispatch
- Dynamic Method Binding

These terms are closely related and commonly used to describe this behaviour.

**Important:** Runtime polymorphism through overriding requires inheritance (class inheritance or interface implementation).

## 5. Compile-Time vs Runtime Polymorphism

| Feature | Compile-Time | Runtime |
|---|---|---|
| Technique | Overloading | Overriding |
| Method name | Same | Same |
| Parameters | Must differ | Must match |
| Inheritance required? | No | Yes |
| Method selection | Compile time | Runtime |
| Also called | Static binding | Dynamic binding |

## 6. Important Concepts to Remember

### 1. Can we overload the `main()` method?

Yes!

```java
public static void main(String[] args) { }

public static void main(int a) { }
```

Java allows it, but the JVM uses the standard `main(String[] args)` entry point.

### 2. Can we override a static method?

No. Static methods belong to the class, not individual objects. A child class can hide a static method, but that is called **method hiding**, not overriding.

### 3. Can we override a final method?

No. A `final` method cannot be overridden.

### 4. Can we override a private method?

No. Private methods are not inherited or visible to subclasses for overriding.

### 5. Is `@Override` mandatory?

No. It is optional but recommended. It helps the compiler detect mistakes in your intended overriding.

## 7. Quick Revision

- Polymorphism = Many forms.
- Compile-time polymorphism = Method overloading.
- Runtime polymorphism = Method overriding.
- Overloading = Same method name, different parameters.
- Overriding = Child class redefines an inherited method.
- Overloading does not require inheritance.
- Overriding requires inheritance or interface implementation.
- Runtime polymorphism uses dynamic method dispatch.
- A parent reference can point to a child object.
- `@Override` is optional but recommended.

## 8. Test Your Understanding

### Question 1

**Which type of polymorphism is achieved through method overloading?**

- Runtime
- Compile-time
- Both

**Correct Answer: Compile-time**

The compiler selects the overloaded method based on the arguments.

### Question 2

**What determines which overridden method executes?**

- Reference variable type only
- Actual object type
- Variable name

**Correct Answer: Actual object type**

Dynamic method dispatch selects the implementation based on the actual object type.

### Question 3

**Can method overloading happen without inheritance?**

- Yes
- No

**Correct Answer: Yes**

You can define multiple methods with different parameter lists in the same class.

### Question 4

**Can we overload methods by changing only their return type?**

- Yes
- No

**Correct Answer: No**

The parameter list must differ. Return type alone is not sufficient.

---

**Your score: 3/4**

**Polymorphism revision complete.**

### Final Mental Model

- **Overloading** → Same name, different inputs.
- **Overriding** → Same method, different implementations.

That's the core of polymorphism in Java.