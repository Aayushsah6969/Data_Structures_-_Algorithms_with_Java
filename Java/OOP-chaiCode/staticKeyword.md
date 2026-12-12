# Java OOP – `static` Keyword (Revision Notes)

## 1. What is the `static` keyword?

The `static` keyword in Java is used to declare members that belong to the **class itself rather than individual objects**.

In simple terms:

- Normal (instance) members belong to individual objects.
- Static members belong to the class.
- Static members are shared among all objects of that class.

**Real-world example:**

Imagine a university has 500 students.

Every student has:

- Their own name.
- Their own roll number.
- Their own age.

But all students share:

- The same university name.
- The same university address.

It makes sense to keep the common information static rather than creating separate copies for every student.

## 2. Types of Static Members in Java

The `static` keyword can be used with:

1. Static variables (fields)
2. Static methods
3. Static blocks
4. Static nested classes

Let's understand each.

## 3. Static Variables (Static Fields)

A variable declared using the `static` keyword inside a class is called a static variable.

- It belongs to the class, not individual objects.
- Only one shared copy exists per class (per class loader).
- All objects share the same variable.
- It can be accessed using the class name.

### Coding Example – University Management

```java
class Student {

    // Instance fields: Every student has separate copies.
    String name;
    int rollNumber;

    // Static field: Shared by all Student objects.
    static String university = "KIIT University";


    Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    void display() {
        System.out.println(name);
        System.out.println(rollNumber);
        System.out.println(university);
    }
}


public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("Aayush", 101);
        Student s2 = new Student("Rahul", 102);

        s1.display();
        s2.display();

        // Changing the shared static variable.
        Student.university = "IIT Bhubaneswar";

        System.out.println(s1.university);
        System.out.println(s2.university);
    }
}
```

**Output (relevant portion):**

```text
Aayush
101
KIIT University

Rahul
102
KIIT University

IIT Bhubaneswar
IIT Bhubaneswar
```

Notice that changing the university name through the class affects both students because they share the same static field.

### Memory Concept

**Student s1**

- name = Aayush
- rollNumber = 101

**Student s2**

- name = Rahul
- rollNumber = 102

**One shared static field**

`Student.university = IIT Bhubaneswar`

## 4. Static Methods

A method declared using the `static` keyword belongs to the class rather than an individual object.

- It can be called without creating an object.
- It is generally accessed using the class name.
- It can directly access static members.
- It cannot directly access instance variables or instance methods because those belong to objects.

### Coding Example – Utility Calculator

```java
class Calculator {

    // Static method: Belongs to the class.
    static int add(int a, int b) {
        return a + b;
    }

    static int multiply(int a, int b) {
        return a * b;
    }
}


public class Main {

    public static void main(String[] args) {

        // No Calculator object is required.
        int sum = Calculator.add(10, 20);

        int product = Calculator.multiply(5, 4);

        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);
    }
}
```

**Output:**

```text
Sum: 30
Product: 20
```

### Important Restriction

A static method cannot directly access an instance variable.

```java
class Student {

    String name = "Aayush";

    static void display() {

        // Compilation error!
        // System.out.println(name);
    }
}
```

**Why?**

Because `name` belongs to an individual Student object, whereas `display()` belongs to the class.

However, a static method can access instance members through an object reference.

## 5. Static Block

A static block is a block of code declared using the `static` keyword.

- It executes automatically when the class is initialized.
- It executes only once per class initialization.
- It is generally used to initialize static variables or perform one-time setup.

### Coding Example

```java
class Database {

    static String databaseName;

    // Static block
    static {
        databaseName = "CompanyDB";

        System.out.println("Database initialized!");
    }
}


public class Main {

    public static void main(String[] args) {

        System.out.println(Database.databaseName);
    }
}
```

**Output:**

```text
Database initialized!
CompanyDB
```

Notice that the static block executes automatically before the class's static field is accessed.

## 6. Static Nested Class

Java allows a class to be declared static inside another class.

Such a class is called a **static nested class**.

- It belongs to the outer class rather than an outer-class object.
- It can be instantiated without creating an object of the outer class.
- It can directly access the outer class's static members.
- It cannot directly access the outer class's instance members.

### Coding Example

```java
class Company {

    static String companyName = "Tech Solutions";

    static class Department {

        void display() {
            System.out.println(companyName);
        }
    }
}


public class Main {

    public static void main(String[] args) {

        // No Company object required.
        Company.Department dept =
            new Company.Department();

        dept.display();
    }
}
```

**Output:**

```text
Tech Solutions
```

## 7. Static vs Instance Members

| Feature | Static | Instance |
|---|---|---|
| Belongs to | Class | Object |
| Copies | Shared | Separate per object |
| Access | Class name preferred | Object reference |
| Object required? | No | Yes |
| Directly accesses instance members? | No | Yes |
| Memory association | Class-level | Object-level |

## 8. Important Rules of the `static` Keyword

1. Static variables are shared among objects of the same class.
2. Static methods can be called without creating objects.
3. Static methods can directly access static members.
4. Static methods cannot directly access instance members.
5. Static blocks execute automatically during class initialization.
6. Static nested classes can exist without an outer-class object.
7. Static methods cannot be overridden in the normal polymorphic sense. They can be hidden by child classes.
8. The `this` and `super` keywords cannot be used directly inside a static context.

## 9. Why is the `main()` Method Static?

You've probably noticed that we always write:

```java
public static void main(String[] args)
```

**Why `static`?**

Because the JVM needs to execute the `main()` method as the program's entry point without first creating an object of the Main class.

If `main()` were not static, the JVM would need an object to invoke it.

## 10. Quick Revision

- `static` = Belongs to the class rather than individual objects.
- Static variable = Shared data among objects.
- Static method = Can be called without creating an object.
- Static block = Executes automatically during class initialization.
- Static nested class = Can be instantiated without an outer-class object.
- Static methods cannot directly access instance members.
- Static methods cannot use `this` or `super` directly.
- Static methods are hidden, not overridden.
- `main()` is static so JVM can invoke it without creating a Main object.

## Final Mental Model

Imagine a university:

- Student name → Instance variable (different for every student).
- Student roll number → Instance variable.
- University name → Static variable (shared by all students).
- University-level utility method → Static method.
- Initial university configuration → Static block.

**Remember:**

`static` = One class-level member shared across objects, rather than a separate member belonging to each object.

---

**Static keyword revision complete.**