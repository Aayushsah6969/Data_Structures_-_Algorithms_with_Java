# Java OOP – Inheritance (Revision Notes)

## 1. What is Inheritance?

**Inheritance is an OOP concept in which one class acquires the properties (fields) and behaviours (methods) of another class.**

In simple terms:

- A class can reuse the code of another class.
- The existing class is called the **Parent Class (Superclass)**.
- The class that inherits from it is called the **Child Class (Subclass)**.

**Real-world example:**

Imagine a company has different types of employees:

- Developer
- Manager
- HR Executive

All employees share common information:

- Name
- Employee ID
- Salary
- Login to the company system

Instead of writing these common properties and methods separately in every class, we create a common `Employee` parent class and let the other classes inherit from it.

This promotes **code reusability**.

## 2. Syntax of Inheritance in Java

Java uses the `extends` keyword to implement class inheritance.

```java
class Parent {
    // Fields and methods
}

class Child extends Parent {
    // Additional fields and methods
}
```

## 3. Practical Java Example – Employee Management System

```java
// Parent class
class Employee {

    String name;
    int employeeId;

    void login() {
        System.out.println(name + " logged in.");
    }
}


// Child class
class Developer extends Employee {

    String programmingLanguage;

    void writeCode() {
        System.out.println(name + " is coding in "
                           + programmingLanguage);
    }
}


// Main class
public class Main {

    public static void main(String[] args) {

        Developer dev = new Developer();

        // Inherited fields from Employee
        dev.name = "Aayush";
        dev.employeeId = 101;

        // Developer's own field
        dev.programmingLanguage = "Java";

        // Inherited method
        dev.login();

        // Developer's own method
        dev.writeCode();
    }
}
```

**Output:**

```text
Aayush logged in.
Aayush is coding in Java
```

**What's happening?**

- `Developer extends Employee` means Developer inherits from Employee.
- Developer gets access to the accessible fields and methods of Employee.
- Developer can also define its own fields and methods.
- We don't need to rewrite the `login()` method inside Developer.

**Important:** Constructors are not inherited, and private members cannot be directly accessed by subclasses.

## 4. Types of Inheritance in Java

Java has five commonly discussed inheritance structures.

### 1. Single Inheritance

One child class inherits from one parent class.

```java
class Employee { }

class Developer extends Employee { }
```

**Employee → Developer**

### 2. Multilevel Inheritance

A class inherits from a child class, creating multiple levels of inheritance.

```java
class Employee { }

class Developer extends Employee { }

class SeniorDeveloper extends Developer { }
```

**Employee → Developer → SeniorDeveloper**

Here, SeniorDeveloper inherits accessible members from both Developer and Employee.

### 3. Hierarchical Inheritance

Multiple child classes inherit from the same parent class.

```java
class Employee { }

class Developer extends Employee { }

class Manager extends Employee { }

class HRExecutive extends Employee { }
```

**Employee → Developer, Manager, HRExecutive**

### 4. Multiple Inheritance

One child class inherits from multiple parent classes.

```java
// Not allowed in Java using classes!

class A { }

class B { }

// Compilation error
class C extends A, B { }
```

Java does not support multiple inheritance through classes because it can create ambiguity, such as the Diamond Problem.

**However:** Java supports multiple inheritance of type through interfaces.

```java
interface Payment {
    void pay();
}

interface Notification {
    void notifyUser();
}

class Order implements Payment, Notification {

    public void pay() { }

    public void notifyUser() { }
}
```

### 5. Hybrid Inheritance

A combination of two or more types of inheritance.

Java does not support hybrid inheritance through classes alone if it requires multiple inheritance, but it can achieve hybrid structures using interfaces.

## 5. Method Overriding in Inheritance

A child class can provide its own implementation of a method already defined in its parent class.

This is called **Method Overriding**.

**Example:**

```java
class Employee {

    void calculateBonus() {
        System.out.println("Standard employee bonus");
    }
}

class Manager extends Employee {

    @Override
    void calculateBonus() {
        System.out.println("Manager bonus with leadership allowance");
    }
}
```

Here:

- Both classes have a method named `calculateBonus()`.
- The child class provides a different implementation.
- `@Override` tells Java that we intend to override the parent method.

**Important rules:**

- Method name and parameter list must match.
- Return type must be the same or covariant.
- Access visibility cannot be more restrictive than the overridden method.
- `private`, `static` and `final` methods have special rules and cannot be overridden in the usual sense.

Method overriding is an important foundation of **Runtime Polymorphism**.

## 6. The `super` Keyword

The `super` keyword refers to the immediate parent class.

It is mainly used for three purposes:

**1. Accessing parent class fields**

```java
super.name;
```

**2. Calling parent class methods**

```java
super.calculateBonus();
```

**3. Calling parent class constructors**

```java
super();
```

**Example:**

```java
class Employee {

    Employee() {
        System.out.println("Employee constructor");
    }
}

class Developer extends Employee {

    Developer() {
        super(); // Calls parent constructor
        System.out.println("Developer constructor");
    }
}
```

**Output:**

```text
Employee constructor
Developer constructor
```

**Remember:** A `super()` constructor call must be the first statement in a constructor. If omitted, Java inserts an implicit no-argument `super()` call when possible.

## 7. Important Rules of Inheritance

| Concept | Explanation |
|---|---|
| `extends` | Used for class inheritance |
| Parent class | Class being inherited |
| Child class | Class that inherits |
| Constructors | Not inherited |
| Private members | Not directly accessible in subclasses |
| Protected members | Accessible in subclasses, subject to package/inheritance rules |
| Public members | Accessible wherever the class and member are accessible |
| `super` | Refers to the immediate parent class |
| `final` class | Cannot be inherited |
| `final` method | Cannot be overridden |
| `static` method | Can be hidden, not overridden |

## 8. Inheritance vs Encapsulation vs Abstraction

| Concept | Main Purpose |
|---|---|
| Inheritance | Code reusability |
| Encapsulation | Data protection and controlled access |
| Abstraction | Hiding implementation complexity |

## 9. Quick Revision – Remember These Points

1. Inheritance allows one class to acquire accessible properties and behaviours of another class.
2. Java uses the `extends` keyword for class inheritance.
3. Parent class = Superclass; Child class = Subclass.
4. Inheritance promotes code reusability.
5. Java supports single, multilevel and hierarchical class inheritance.
6. Java does not support multiple inheritance through classes.
7. Multiple inheritance can be achieved through interfaces.
8. Method overriding allows a child class to redefine an inherited method.
9. `super` is used to access parent class members and constructors.
10. Constructors are not inherited.
11. A `final` class cannot be extended.

---

**Inheritance revision complete.**

### One Mental Model to Remember

Inheritance = **IS-A relationship + Code Reusability.**

For example:

- Developer IS AN Employee.
- Manager IS AN Employee.
- SeniorDeveloper IS A Developer.

If the IS-A relationship makes sense, inheritance is often a suitable design choice.