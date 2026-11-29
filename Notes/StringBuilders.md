# **Java StringBuilder Cheat Sheet**

`StringBuilder` is one of the most useful classes for DSA problems involving strings.

**Why do we need it?**

Strings in Java are immutable — every time you modify a `String`, Java creates a new object.

`StringBuilder` is mutable — it lets you modify the same object without creating a new one each time.

```
String s = "Hello";
s = s + " World";  // Creates a new String

StringBuilder sb = new StringBuilder("Hello");
sb.append(" World"); // Modifies the same StringBuilder
```

## **1. Very Important Methods**

These are the methods you should know well for coding problems.

| Method           | Purpose                     | Example                |
| ---------------- | --------------------------- | ---------------------- |
| `append()`       | Adds content at the end     | `sb.append("abc")`     |
| `insert()`       | Inserts content at an index | `sb.insert(1, "abc")`  |
| `delete()`       | Deletes a range             | `sb.delete(1, 3)`      |
| `deleteCharAt()` | Deletes one character       | `sb.deleteCharAt(2)`   |
| `reverse()`      | Reverses the content        | `sb.reverse()`         |
| `charAt()`       | Gets character at index     | `sb.charAt(0)`         |
| `setCharAt()`    | Replaces character at index | `sb.setCharAt(0, 'A')` |
| `length()`       | Returns current length      | `sb.length()`          |
| `toString()`     | Converts to String          | `sb.toString()`        |
| `substring()`    | Extracts part as String     | `sb.substring(1, 4)`   |

### **Examples**

**1.&#x20;**`append()`

Adds content to the end.

```
StringBuilder sb = new StringBuilder("Hello");

sb.append(" World");

System.out.println(sb); // Hello World
```

You can append different data types too:

```
sb.append(123);
sb.append('A');
sb.append(true);
```

**2.&#x20;**`insert()`

Inserts content at a particular index.

```
StringBuilder sb = new StringBuilder("Helo");

sb.insert(3, "l");

System.out.println(sb); // Hello
```

**3.&#x20;**`delete()`

Deletes characters from `start` to `end - 1`.

```
StringBuilder sb = new StringBuilder("Hello");

sb.delete(1, 4);

System.out.println(sb); // Ho
```

Remember: the ending index is exclusive.

**4.&#x20;**`deleteCharAt()`

Deletes a single character.

```
StringBuilder sb = new StringBuilder("Hello");

sb.deleteCharAt(1);

System.out.println(sb); // Hllo
```

**5.&#x20;**`reverse()`

```
StringBuilder sb = new StringBuilder("Hello");

sb.reverse();

System.out.println(sb); // olleH
```

**6.&#x20;**`setCharAt()`

Changes the character at a particular index.

```
StringBuilder sb = new StringBuilder("hello");

sb.setCharAt(0, 'H');

System.out.println(sb); // Hello
```

**7.&#x20;**`charAt()`

```
StringBuilder sb = new StringBuilder("Java");

char ch = sb.charAt(1);

System.out.println(ch); // a
```

**8.&#x20;**`substring()`

Returns a `String`, not a `StringBuilder`.

```
StringBuilder sb = new StringBuilder("Programming");

String s1 = sb.substring(0, 7);

System.out.println(s1); // Program
```

## **2. Important Methods**

| Method             | Purpose                        | Example                  |
| ------------------ | ------------------------------ | ------------------------ |
| `indexOf()`        | Finds first occurrence         | `sb.indexOf("a")`        |
| `lastIndexOf()`    | Finds last occurrence          | `sb.lastIndexOf("a")`    |
| `replace()`        | Replaces characters in a range | `sb.replace(0, 2, "Hi")` |
| `capacity()`       | Returns allocated capacity     | `sb.capacity()`          |
| `ensureCapacity()` | Ensures minimum capacity       | `sb.ensureCapacity(50)`  |
| `setLength()`      | Changes the length             | `sb.setLength(5)`        |

### **Examples**

`replace(start, end, str)`

Replaces characters from `start` to `end - 1`.

```
StringBuilder sb = new StringBuilder("Hello");

sb.replace(1, 4, "i");

System.out.println(sb); // Hio
```

`indexOf()`**&#x20;and&#x20;**`lastIndexOf()`

```
StringBuilder sb = new StringBuilder("banana");

System.out.println(sb.indexOf("a"));     // 1
System.out.println(sb.lastIndexOf("a")); // 5
```

`setLength()`

```
StringBuilder sb = new StringBuilder("Hello");

sb.setLength(3);

System.out.println(sb); // Hel
```

If you increase the length, the extra positions are filled with null characters (`'\0'`).

`capacity()`

Capacity is the amount of character storage currently allocated, not the number of characters being used.

```
StringBuilder sb = new StringBuilder();

System.out.println(sb.length());   // 0
System.out.println(sb.capacity()); // 16
```

## **3. String vs StringBuilder**

| Feature                                | String               | StringBuilder            |
| -------------------------------------- | -------------------- | ------------------------ |
| Mutable?                               | No                   | Yes                      |
| Modification                           | Creates a new String | Modifies existing object |
| `append()`                             | Not available        | Available                |
| `reverse()`                            | Not available        | Available                |
| `setCharAt()`                          | Not available        | Available                |
| Performance for repeated modifications | Usually slower       | Usually faster           |
| Thread-safe?                           | Immutable            | No                       |

### **Example: Why StringBuilder is useful**

Suppose you want to build a string containing numbers from 1 to 5.

Using String:

```
String s = "";

for (int i = 1; i <= 5; i++) {
    s = s + i;
}
```

Using StringBuilder:

```
StringBuilder sb = new StringBuilder();

for (int i = 1; i <= 5; i++) {
    sb.append(i);
}

String result = sb.toString();
```

For repeated modifications, `StringBuilder` is generally more efficient.

## **4. StringBuilder Conversion Tricks**

**String to StringBuilder**

```
String s = "Hello";

StringBuilder sb = new StringBuilder(s);
```

**StringBuilder to String**

```
StringBuilder sb = new StringBuilder("Hello");

String s = sb.toString();
```

**Character array to StringBuilder**

```
char[] arr = {'J', 'a', 'v', 'a'};

StringBuilder sb = new StringBuilder(new String(arr));
```

**StringBuilder to character array**

```
StringBuilder sb = new StringBuilder("Java");

char[] arr = sb.toString().toCharArray();
```

## **5. Common DSA Patterns**

These are particularly useful in LeetCode problems.

### **Pattern 1: Build a string inside a loop**

```
StringBuilder sb = new StringBuilder();

for (int i = 0; i < 5; i++) {
    sb.append(i);
}

return sb.toString();
```

### **Pattern 2: Reverse a string**

```
StringBuilder sb = new StringBuilder(s);

sb.reverse();

return sb.toString();
```

### **Pattern 3: Modify a character**

```
StringBuilder sb = new StringBuilder(s);

sb.setCharAt(0, 'A');

return sb.toString();
```

### **Pattern 4: Remove the last character**

```
StringBuilder sb = new StringBuilder("Hello");

sb.deleteCharAt(sb.length() - 1);
```

### **Pattern 5: Use two pointers to reverse**

```
StringBuilder sb = new StringBuilder(s);

int left = 0;
int right = sb.length() - 1;

while (left < right) {
    char temp = sb.charAt(left);

    sb.setCharAt(left, sb.charAt(right));
    sb.setCharAt(right, temp);

    left++;
    right--;
}
```

## **6. Time Complexity Quick Reference**

| Operation        | Typical Time Complexity           |
| ---------------- | --------------------------------- |
| `length()`       | O(1)                              |
| `charAt()`       | O(1)                              |
| `setCharAt()`    | O(1)                              |
| `append()`       | Amortized O(1)                    |
| `insert()`       | O(n)                              |
| `delete()`       | O(n)                              |
| `deleteCharAt()` | O(n)                              |
| `reverse()`      | O(n)                              |
| `substring()`    | O(k), where k is extracted length |
| `toString()`     | O(n)                              |

*Here, n is the current length of the StringBuilder.*

## **7. Quick Revision — Must Remember**

```
StringBuilder sb = new StringBuilder("Hello");

sb.append(" World");       // Add at end
sb.insert(0, "Hey ");      // Insert at index
sb.delete(0, 2);           // Delete range [0, 2)
sb.deleteCharAt(0);        // Delete one character
sb.reverse();              // Reverse
sb.setCharAt(0, 'A');      // Change character
sb.charAt(0);              // Get character
sb.length();               // Get length
sb.indexOf("H");           // Find first occurrence
sb.lastIndexOf("l");       // Find last occurrence
sb.substring(0, 3);        // Extract as String
sb.replace(0, 2, "Hi");    // Replace range
sb.toString();             // Convert to String
```

## **8. What to Focus on for DSA**

Must master

1. `append()`
2. `reverse()`
3. `charAt()`
4. `setCharAt()`
5. `deleteCharAt()`
6. `delete()`
7. `insert()`
8. `toString()`
9. `length()`

**One important takeaway:** Whenever you need to repeatedly build or modify a string inside a loop, consider using `StringBuilder` instead of `String`.

That one habit will help you in problems involving palindrome construction, string reversal, character manipulation, and generating answers.