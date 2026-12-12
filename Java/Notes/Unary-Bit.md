# **Java Bitwise Operators & Bit Manipulation Cheat Sheet**

These are important for DSA, especially **arrays, numbers, XOR problems, bitmasking, and optimization**.

We'll build this from the basics:

1. Unary operators
2. Binary number system
3. Bitwise operators
4. Bit manipulation tricks
5. Important formulas and Java code
6. Common DSA patterns

All examples use Java.

# **1. Unary Operators**

Unary operators work on **one operand**.

### **A. Unary plus (**`+`**)**

Indicates a positive value. Usually not needed because numbers are positive by default.

```
int a = 10;
int b = +a;  // 10
```

### **B. Unary minus (**`-`**)**

Changes the sign.

```
int a = 10;
System.out.println(-a); // -10
```

### **C. Increment (**`++`**)**

Increases a value by 1.

There are two types:

**Pre-increment:&#x20;**`++a`

First increment, then use the value.

```
int a = 5;
int b = ++a;

System.out.println(a); // 6
System.out.println(b); // 6
```

**Post-increment:&#x20;**`a++`

First use the value, then increment.

```
int a = 5;
int b = a++;

System.out.println(a); // 6
System.out.println(b); // 5
```

### **D. Decrement (**`--`**)**

Decreases a value by 1.

```
int a = 5;

System.out.println(--a); // 4
System.out.println(a--); // 4
System.out.println(a);   // 3
```

### **E. Logical NOT (**`!`**)**

Reverses a boolean value.

```
boolean isValid = true;

System.out.println(!isValid); // false
```

### **F. Bitwise complement (**`~`**)**

Flips every bit:

- `0` becomes `1`
- `1` becomes `0`

```
int a = 5;
System.out.println(~a); // -6
```

Why `-6`? Because Java uses signed two's-complement representation for integers.

Useful identity:

\\[ \boxed{\sim n = -(n+1)} \\]

For example:

```
~5  // -6
~10 // -11
~0  // -1
```

# **2. Binary Number System**

Computers represent integers using bits: `0` and `1`.

Each position represents a power of 2.

Example:

```
Decimal:  13

Binary:   1101

Position: 3  2  1  0
Value:    8  4  2  1
```

Therefore:

\\[ 13 = 8 + 4 + 1 \\]

| Decimal | Binary |
| ------- | ------ |
| 0       | 0000   |
| 1       | 0001   |
| 2       | 0010   |
| 3       | 0011   |
| 4       | 0100   |
| 5       | 0101   |
| 6       | 0110   |
| 7       | 0111   |
| 8       | 1000   |
| 9       | 1001   |
| 10      | 1010   |
| 15      | 1111   |

### **Convert decimal to binary in Java**

```
int n = 13;

System.out.println(Integer.toBinaryString(n)); // 1101
```

### **Convert binary to decimal**

```
int n = Integer.parseInt("1101", 2);

System.out.println(n); // 13
```

# **3. Bitwise Operators**

Bitwise operators work directly on the binary representation of integers.

Suppose:

```
int a = 5; // 0101
int b = 3; // 0011
```

## **A. AND (**`&`**)**

Returns `1` only when **both bits are 1**.

| A | B | A & B |
| - | - | ----- |
| 0 | 0 | 0     |
| 0 | 1 | 0     |
| 1 | 0 | 0     |
| 1 | 1 | 1     |

Example:

```
  0101  (5)
& 0011  (3)
-------
  0001  (1)
```

```
System.out.println(5 & 3); // 1
```

**Remember:** AND is commonly used to check whether a particular bit is set.

## **B. OR (**`|`**)**

Returns `1` if **at least one bit is 1**.

| A | B | A \| B |
| - | - | ------ |
| 0 | 0 | 0      |
| 0 | 1 | 1      |
| 1 | 0 | 1      |
| 1 | 1 | 1      |

Example:

```
  0101  (5)
| 0011  (3)
-------
  0111  (7)
```

```
System.out.println(5 | 3); // 7
```

## **C. XOR (**`^`**)**

Returns `1` when the bits are **different**.

| A | B | A ^ B |
| - | - | ----- |
| 0 | 0 | 0     |
| 0 | 1 | 1     |
| 1 | 0 | 1     |
| 1 | 1 | 0     |

Example:

```
  0101  (5)
^ 0011  (3)
-------
  0110  (6)
```

```
System.out.println(5 ^ 3); // 6
```

**Important XOR properties:**

```
a ^ 0 = a
a ^ a = 0
a ^ b = b ^ a
(a ^ b) ^ c = a ^ (b ^ c)
```

These properties are extremely useful in DSA.

## **D. Left Shift (**`<<`**)**

Shifts bits to the left by a specified number of positions.

```
int a = 5; // 0101

System.out.println(a << 1); // 10
System.out.println(a << 2); // 20
```

Visual:

```
5       = 00000101
5 << 1  = 00001010  (10)
5 << 2  = 00010100  (20)
```

For ordinary non-overflowing positive integers:

\\[ n << k = n \times 2^k \\]

## **E. Right Shift (**`>>`**)**

Shifts bits to the right, preserving the sign bit (arithmetic right shift).

```
int a = 20;

System.out.println(a >> 1); // 10
System.out.println(a >> 2); // 5
```

For positive integers, this is equivalent to integer division by powers of 2.

\\[ n >> k \approx \frac{n}{2^k} \\]

The result rounds down for non-negative integers.

## **F. Unsigned Right Shift (**`>>>`**)**

Shifts bits right and fills the leftmost positions with zeros.

```
int a = -8;

System.out.println(a >> 1);
System.out.println(a >>> 1);
```

Difference:

| Operator | What fills leftmost bits? |
| -------- | ------------------------- |
| `>>`     | Original sign bit         |
| `>>>`    | Zero                      |

Most beginner DSA problems use `>>`, but you should know both.

# **4. Bit Manipulation Techniques**

This is the most important section for coding interviews.

Assume we have an integer `n`.

## **A. Check whether the K-th bit is set**

Bit positions start from **0, from the right**.

Example:

```
Number = 13

Binary = 1101

Index  = 3210
```

To check whether bit `k` is set:

```
(n & (1 << k)) != 0
```

Example:

```
int n = 13;
int k = 2;

if ((n & (1 << k)) != 0) {
    System.out.println("Set");
} else {
    System.out.println("Not Set");
}
```

Why does this work?

```
n          = 1101
1 << 2     = 0100
             ----
n & mask   = 0100
```

The result is non-zero, so bit 2 is set.

## **B. Set the K-th bit**

Setting means changing a bit to `1`.

```
n = n | (1 << k);
```

Example:

```
n          = 1001
1 << 1     = 0010
             ----
Result     = 1011
```

## **C. Clear the K-th bit**

Clearing means changing a bit to `0`.

```
n = n & ~(1 << k);
```

Example:

```
n          = 1101
~(1 << 2)  = 1011  (considering these 4 bits)
             ----
Result     = 1001
```

## **D. Toggle the K-th bit**

Toggle means:

- `0` becomes `1`
- `1` becomes `0`

```
n = n ^ (1 << k);
```

Example:

```
n          = 1101
1 << 2     = 0100
             ----
Result     = 1001
```

## **E. Remove the rightmost set bit**

This is a very popular trick.

```
n = n & (n - 1);
```

Example:

```
n       =  101100
n - 1   =  101011
          --------
AND     =  101000
```

It removes the rightmost `1`.

## **F. Extract the rightmost set bit**

```
int rightmost = n & -n;
```

Example:

```
n       =  101100
-n      =  010100  (simplified illustration)
          --------
AND     =  000100
```

The result contains only the rightmost set bit.

## **G. Check whether a number is a power of 2**

A positive power of 2 has exactly one set bit.

Examples:

```
1  = 0001
2  = 0010
4  = 0100
8  = 1000
```

Use:

```
n > 0 && (n & (n - 1)) == 0
```

Why?

Removing the rightmost set bit from a power of 2 leaves zero.

## **5. More Useful Bit Manipulation Tricks**

### **A. Check whether a number is odd or even**

The last bit determines whether a number is odd or even.

```
Even:  10 = 1010  → last bit 0
Odd:   11 = 1011  → last bit 1
```

Use:

```
if ((n & 1) == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

### **B. Count the number of set bits**

A set bit is simply a bit whose value is `1`.

Example:

```
13 = 1101

Number of set bits = 3
```

**Approach 1: Using Java's built-in method**

```
int n = 13;

System.out.println(Integer.bitCount(n)); // 3
```

**Approach 2: Using bit manipulation**

```
int count = 0;

while (n > 0) {
    n = n & (n - 1);
    count++;
}
```

Each iteration removes one set bit.

Time complexity: \\(O(\text{number of set bits})\\).

### **C. Find the position of the rightmost set bit**

Java provides:

```
int n = 12; // 1100

System.out.println(Integer.numberOfTrailingZeros(n)); // 2
```

This returns the number of zeros after the rightmost set bit.

For `n = 0`, it returns `32` because an `int` has 32 bits.

### **D. Find the position of the leftmost set bit**

```
int n = 12;

int position = 31 - Integer.numberOfLeadingZeros(n);

System.out.println(position); // 3
```

This returns the zero-based index of the highest set bit for positive numbers.

### **E. Swap two numbers using XOR**

```
int a = 5;
int b = 10;

a = a ^ b;
b = a ^ b;
a = a ^ b;

System.out.println(a); // 10
System.out.println(b); // 5
```

This works because:

```
a ^ a = 0
a ^ 0 = a
```

However, in normal Java code, a temporary variable is usually clearer and safer. XOR swapping is mainly useful to understand XOR properties.

## **6. Java Built-in Bit Methods**

Java provides several useful methods through the `Integer` class.

| Method                     | Purpose                           | Example                            |
| -------------------------- | --------------------------------- | ---------------------------------- |
| `toBinaryString(n)`        | Converts integer to binary string | `Integer.toBinaryString(10)`       |
| `bitCount(n)`              | Counts set bits                   | `Integer.bitCount(7)`              |
| `highestOneBit(n)`         | Returns only the highest set bit  | `Integer.highestOneBit(10)`        |
| `lowestOneBit(n)`          | Returns only the lowest set bit   | `Integer.lowestOneBit(10)`         |
| `numberOfLeadingZeros(n)`  | Counts leading zeros              | `Integer.numberOfLeadingZeros(8)`  |
| `numberOfTrailingZeros(n)` | Counts trailing zeros             | `Integer.numberOfTrailingZeros(8)` |
| `reverse(n)`               | Reverses all 32 bits              | `Integer.reverse(5)`               |
| `rotateLeft(n, k)`         | Rotates bits left                 | `Integer.rotateLeft(5, 2)`         |
| `rotateRight(n, k)`        | Rotates bits right                | `Integer.rotateRight(5, 2)`        |

Examples:

```
int n = 10; // Binary: 1010

System.out.println(Integer.bitCount(n));       // 2
System.out.println(Integer.highestOneBit(n));  // 8
System.out.println(Integer.lowestOneBit(n));   // 2
System.out.println(Integer.toBinaryString(n)); // 1010
```

Note: `highestOneBit()` and `lowestOneBit()` return integer values, not bit positions.

## **7. Bitmasking**

Bitmasking means using bits to represent multiple boolean states in a single integer.

Imagine you have three permissions:

- Read
- Write
- Execute

Represent them using individual bits:

```
int READ    = 1; // 001
int WRITE   = 2; // 010
int EXECUTE = 4; // 100
```

### **A. Enable multiple permissions**

```
int permissions = READ | WRITE;
```

Binary:

```
READ       = 001
WRITE      = 010
             ---
permissions= 011
```

### **B. Check a permission**

```
if ((permissions & READ) != 0) {
    System.out.println("Read permission enabled");
}
```

### **C. Add a permission**

```
permissions |= EXECUTE;
```

### **D. Remove a permission**

```
permissions &= ~WRITE;
```

### **E. Toggle a permission**

```
permissions ^= READ;
```

**Where is bitmasking useful?**

- Representing subsets.
- Tracking visited states.
- Dynamic programming with bitmasks.
- Permission systems.
- State compression.

## **8. Generate All Subsets Using Bit Manipulation**

This is a very common DSA application.

Suppose:

```
int[] arr = {10, 20, 30};
```

There are \\(2^3 = 8\\) possible subsets.

We use binary numbers to decide which elements to include.

| Mask | Binary | Selected elements |
| ---- | ------ | ----------------- |
| 0    | 000    | `{}`              |
| 1    | 001    | `{10}`            |
| 2    | 010    | `{20}`            |
| 3    | 011    | `{10, 20}`        |
| 4    | 100    | `{30}`            |
| 5    | 101    | `{10, 30}`        |
| 6    | 110    | `{20, 30}`        |
| 7    | 111    | `{10, 20, 30}`    |

### **Java code**

```
int[] arr = {10, 20, 30};

int n = arr.length;

for (int mask = 0; mask < (1 << n); mask++) {

    for (int i = 0; i < n; i++) {

        if ((mask & (1 << i)) != 0) {
            System.out.print(arr[i] + " ");
        }
    }

    System.out.println();
}
```

**Understand the logic:**

- `1 << n` gives \\(2^n\\), the total number of subsets.
- Each `mask` represents one subset.
- If bit `i` is set, include `arr[i]`.
- If bit `i` is not set, skip `arr[i]`.

Time complexity: \\(O(n \times 2^n)\\).

## **9. Important Formulas — Quick Revision**

| Task                           | Formula                       |
| ------------------------------ | ----------------------------- |
| Check K-th bit                 | `(n & (1 << k)) != 0`         |
| Set K-th bit                   | `n \\| (1 << k)`              |
| Clear K-th bit                 | `n & ~(1 << k)`               |
| Toggle K-th bit                | `n ^ (1 << k)`                |
| Remove rightmost set bit       | `n & (n - 1)`                 |
| Extract rightmost set bit      | `n & -n`                      |
| Check power of 2               | `n > 0 && (n & (n - 1)) == 0` |
| Check odd                      | `(n & 1) != 0`                |
| Check even                     | `(n & 1) == 0`                |
| Multiply by \\(2^k\\)          | `n << k`                      |
| Divide positive n by \\(2^k\\) | `n >> k`                      |
| Flip all bits                  | `~n`                          |
| Count set bits                 | `Integer.bitCount(n)`         |

## **10. Operator Precedence and Important Warnings**

### **A. Use parentheses**

Prefer:

```
if ((n & (1 << k)) != 0) {
    // Bit is set
}
```

Parentheses make the intended operation clear and prevent precedence mistakes.

### **B.&#x20;**`&`**&#x20;vs&#x20;**`&&`

These are different operators.

| `&`                             | `&&`                                 |
| ------------------------------- | ------------------------------------ |
| Bitwise AND for integers        | Logical AND for booleans             |
| Evaluates both boolean operands | Short-circuits if the first is false |
| Works with integer values       | Works with boolean values            |

```
int a = 5 & 3;

boolean result = true && false;
```

### **C.&#x20;**`|`**&#x20;vs&#x20;**`||`

Similarly:

- `|` is bitwise OR for integers.
- `||` is logical OR for booleans and short-circuits.

### **D. Java integers have fixed bit widths**

| Data type | Number of bits |
| --------- | -------------- |
| `byte`    | 8              |
| `short`   | 16             |
| `int`     | 32             |
| `long`    | 64             |

For `long`, use `1L` when creating a bit mask:

```
long mask = 1L << 40;
```

Instead of:

```
int mask = 1 << 40; // Does not produce the intended 64-bit mask
```

Also remember:

- Java's `int` uses 32-bit two's-complement representation.
- Java's `long` uses 64-bit two's-complement representation.
- Shift distances for `int` are effectively taken modulo 32; for `long`, modulo 64.
- Left shifts can overflow. The multiplication identity only holds when the result is representable.

## **11. What to Master for DSA**

Priority 1 — Must know

- Binary representation.
- `&`, `|`, `^`, `~`.
- `<<`, `>>`, `>>>`.
- Check, set, clear and toggle a bit.
- `n & (n - 1)`.
- Power of 2 check.
- Count set bits.
- XOR properties.

Priority 2 — Next level

- Extract rightmost set bit.
- Bitmasking.
- Generate subsets using masks.
- `Integer.bitCount()`.
- `Integer.numberOfLeadingZeros()`.
- `Integer.numberOfTrailingZeros()`.

## **12. Practice Problems**

Try these in order. Don't jump straight into advanced bitmask DP.

| Level  | Problem             | Main concept   |
| ------ | ------------------- | -------------- |
| Easy   | Number of 1 Bits    | Count set bits |
| Easy   | Power of Two        | `n & (n - 1)`  |
| Easy   | Single Number       | XOR            |
| Easy   | Counting Bits       | Bit counting   |
| Medium | Missing Number      | XOR            |
| Medium | Reverse Bits        | Bit shifting   |
| Medium | Subsets             | Bitmasking     |
| Medium | Sum of Two Integers | XOR and carry  |

**My recommendation:** First become comfortable with binary numbers and the four basic bit operations (`&`, `|`, `^`, `~`). Then practise checking, setting, clearing and toggling bits.

Once those click, most beginner bit-manipulation problems become much easier.