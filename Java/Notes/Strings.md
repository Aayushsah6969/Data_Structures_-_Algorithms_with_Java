# **Java Strings – Complete Methods & Functions Cheat Sheet**

Placement-oriented Java String reference for DSA, coding interviews, and competitive programming.

This guide focuses on **String only**. StringBuilder is kept in a separate section at the end, as requested.

First, understand these three things:

- `String` is immutable: once created, its content cannot be changed.
- `StringBuilder` is mutable: you can modify its content without creating a new object for every change.
- `String` is a class in `java.lang`, so you don't need to import it.

# **1. VERY IMPORTANT – Must Know**

These are the String methods you'll frequently use in LeetCode and placement questions.

## **1.&#x20;**`length()`

Returns the number of characters in a String.

```
String s = "Hello";

System.out.println(s.length());

// Output: 5
```

Remember: For arrays, use `arr.length`. For Strings, use `s.length()`.

## **2.&#x20;**`charAt(index)`

Returns the character at the specified index. Indexing starts from 0.

```
String s = "Java";

char ch = s.charAt(2);

// Output: v
```

## **3.&#x20;**`substring(beginIndex)`

Extracts a portion of a String starting from the given index until the end.

```
String s = "Programming";

String result = s.substring(3);

// Output: gramming
```

## **4.&#x20;**`substring(beginIndex, endIndex)`

Extracts characters from `beginIndex` (inclusive) to `endIndex` (exclusive).

```
String s = "Programming";

String result = s.substring(0, 7);

// Output: Program
```

## **5.&#x20;**`equals()`

Compares the actual contents of two Strings. This is the correct way to compare String values.

```
String a = "Java";
String b = "Java";

System.out.println(a.equals(b));

// Output: true
```

## **6.&#x20;**`equalsIgnoreCase()`

Compares two Strings without considering uppercase or lowercase differences.

```
String a = "JAVA";
String b = "java";

System.out.println(a.equalsIgnoreCase(b));

// Output: true
```

## **7.&#x20;**`compareTo()`

Compares two Strings lexicographically (dictionary-style order). Returns a negative number, zero, or a positive number.

```
String a = "Apple";
String b = "Banana";

System.out.println(a.compareTo(b));

// Negative value
```

## **8.&#x20;**`contains()`

Checks whether a String contains a particular sequence of characters.

```
String s = "Hello Java";

System.out.println(s.contains("Java"));

// Output: true
```

## **9.&#x20;**`indexOf()`

Returns the first occurrence index of a character or substring. Returns `-1` if not found.

```
String s = "programming";

System.out.println(s.indexOf('g'));

// Output: 3
```

For a substring:

```
String s = "Hello Java";

System.out.println(s.indexOf("Java"));

// Output: 6
```

## **10.&#x20;**`lastIndexOf()`

Returns the index of the last occurrence of a character or substring.

```
String s = "programming";

System.out.println(s.lastIndexOf('g'));

// Output: 10
```

## **11.&#x20;**`toCharArray()`

Converts a String into a character array. Useful when you need to manipulate individual characters.

```
String s = "Hello";

char[] arr = s.toCharArray();

// Output: ['H', 'e', 'l', 'l', 'o']
```

## **12.&#x20;**`startsWith()`

Checks whether a String starts with a specified prefix.

```
String s = "Programming";

System.out.println(s.startsWith("Pro"));

// Output: true
```

## **13.&#x20;**`endsWith()`

Checks whether a String ends with a specified suffix.

```
String s = "Programming";

System.out.println(s.endsWith("ing"));

// Output: true
```

## **14.&#x20;**`isEmpty()`

Checks whether a String has zero characters.

```
String s = "";

System.out.println(s.isEmpty());

// Output: true
```

Important: `" "` is not empty because it contains a space.

## **15.&#x20;**`isBlank()`

Checks whether a String is empty or contains only whitespace. Available since Java 11.

```
String s = "   ";

System.out.println(s.isBlank());

// Output: true
```

## **16.&#x20;**`replace()`

Replaces all occurrences of a specified character or literal character sequence.

```
String s = "banana";

String result = s.replace('a', 'o');

// Output: bonono
```

Replace a substring:

```
String s = "I love Java";

String result = s.replace("Java", "Python");

// Output: I love Python
```

## **17.&#x20;**`toLowerCase()`

Converts all letters to lowercase.

```
String s = "HELLO JAVA";

System.out.println(s.toLowerCase());

// Output: hello java
```

## **18.&#x20;**`toUpperCase()`

Converts all letters to uppercase.

```
String s = "hello java";

System.out.println(s.toUpperCase());

// Output: HELLO JAVA
```

## **19.&#x20;**`trim()`

Removes leading and trailing characters with a code point less than or equal to U+0020 (commonly spaces and tabs). It does not remove spaces in the middle.

```
String s = "   Hello Java   ";

System.out.println(s.trim());

// Output: Hello Java
```

## **20.&#x20;**`strip()`

Removes leading and trailing Unicode whitespace. Available since Java 11.

```
String s = "   Hello Java   ";

System.out.println(s.strip());

// Output: Hello Java
```

# **2. IMPORTANT – Frequently Used in Placements**

## **21.&#x20;**`split()`

Splits a String into an array of Strings based on a delimiter or regular expression.

```
String s = "Java Python C++";

String[] arr = s.split(" ");

// Output: [Java, Python, C++]
```

Split using comma:

```
String s = "apple,banana,mango";

String[] arr = s.split(",");

// Output: [apple, banana, mango]
```

Important: `split()` accepts a regular expression, not just a literal delimiter.

For example, splitting on a dot requires escaping it:

```
String s = "www.google.com";

String[] arr = s.split("\\.");
```

## **22.&#x20;**`concat()`

Joins two Strings and returns a new String.

```
String a = "Hello";
String b = " Java";

String result = a.concat(b);

// Output: Hello Java
```

## **23.&#x20;**`repeat()`

Repeats a String a specified number of times. Available since Java 11.

```
String s = "Hi ";

System.out.println(s.repeat(3));

// Output: Hi Hi Hi
```

## **24.&#x20;**`matches()`

Checks whether the entire String matches a specified regular expression.

```
String s = "12345";

System.out.println(s.matches("\\d+"));

// Output: true
```

Check whether a String contains only alphabets:

```
String s = "Hello";

boolean result = s.matches("[a-zA-Z]+");
```

## **25.&#x20;**`valueOf()`

Converts different data types into their String representation.

```
int num = 123;

String s = String.valueOf(num);

// Output: "123"
```

Other examples:

```
String a = String.valueOf(10.5);
String b = String.valueOf(true);
String c = String.valueOf('A');
```

## **26.&#x20;**`toString()`

Returns the String representation of an object. For a String object itself, it returns the same String.

```
Integer num = 100;

String s = num.toString();

// Output: "100"
```

## **27.&#x20;**`String.join()`

Joins multiple Strings using a specified delimiter.

```
String result = String.join("-", "Java", "Python", "C++");

// Output: Java-Python-C++
```

Using an array:

```
String[] arr = {"Java", "Python", "C++"};

String result = String.join(", ", arr);

// Output: Java, Python, C++
```

## **28.&#x20;**`regionMatches()`

Compares a particular region of one String with a region of another String.

```
String a = "HelloJava";
String b = "JavaWorld";

boolean result = a.regionMatches(5, b, 0, 4);

// Output: true
```

## **29.&#x20;**`contentEquals()`

Checks whether a String has the same content as a StringBuffer or another CharSequence.

```
String s = "Java";

StringBuilder sb = new StringBuilder("Java");

System.out.println(s.contentEquals(sb));

// Output: true
```

## **30.&#x20;**`intern()`

Returns the canonical representation of a String from the String pool. Useful for understanding Java String memory management.

```
String a = new String("Java");

String b = a.intern();

System.out.println(b == "Java");

// Output: true
```

# **3. GOOD TO KNOW – Advanced / Less Frequently Used**

These methods are useful for advanced String problems, character manipulation, and understanding Java internals.

## **31.&#x20;**`getBytes()`

Converts a String into a byte array using a character encoding.

```
String s = "Java";

byte[] arr = s.getBytes();

// Output: [74, 97, 118, 97] (UTF-8)
```

You can specify the encoding:

```
byte[] arr = s.getBytes(StandardCharsets.UTF_8);
```

## **32.&#x20;**`codePointAt()`

Returns the Unicode code point at a specified index. Useful when dealing with characters outside the basic ASCII range.

```
String s = "Hello";

int value = s.codePointAt(0);

// Output: 72
```

## **33.&#x20;**`codePointBefore()`

Returns the Unicode code point immediately before the specified index.

```
String s = "Hello";

int value = s.codePointBefore(2);

// Output: 101 ('e')
```

## **34.&#x20;**`codePointCount()`

Returns the number of Unicode code points in a specified range.

```
String s = "Hello";

int count = s.codePointCount(0, s.length());

// Output: 5
```

## **35.&#x20;**`offsetByCodePoints()`

Returns an index obtained by moving a specified number of Unicode code points from a starting index.

```
String s = "Hello";

int index = s.offsetByCodePoints(0, 3);

// Output: 3
```

## **36.&#x20;**`compareToIgnoreCase()`

Compares two Strings lexicographically without considering case differences.

```
String a = "JAVA";
String b = "java";

System.out.println(a.compareToIgnoreCase(b));

// Output: 0
```

## **37.&#x20;**`regionMatches()`**&#x20;with ignore-case**

Compares a region of two Strings while ignoring case differences.

```
String a = "HelloJava";
String b = "javaWorld";

boolean result = a.regionMatches(true, 5, b, 0, 4);

// Output: true
```

## **38.&#x20;**`subSequence()`

Returns a portion of a String as a `CharSequence`. Similar to `substring()`.

```
String s = "Programming";

CharSequence result = s.subSequence(0, 7);

// Output: Program
```

## **39.&#x20;**`chars()`

Returns an IntStream of the UTF-16 character values in the String. Useful for frequency calculations and character processing.

```
String s = "ABC";

s.chars().forEach(System.out::println);

// Output: 65, 66, 67
```

Example: Count occurrences of a character.

```
String s = "banana";

long count = s.chars()
              .filter(ch -> ch == 'a')
              .count();

// Output: 3
```

## **40.&#x20;**`codePoints()`

Returns an IntStream of Unicode code points. Unlike `chars()`, it correctly handles supplementary Unicode characters.

```
String s = "Hello";

s.codePoints().forEach(System.out::println);
```

## **41.&#x20;**`formatted()`

Formats a String using format placeholders. Available since Java 15.

```
String name = "John";
int age = 22;

String result = "Name: %s, Age: %d".formatted(name, age);

// Output: Name: John, Age: 22
```

## **42.&#x20;**`String.format()`

Creates a formatted String using placeholders.

```
String name = "John";
int age = 22;

String result = String.format(
    "Name: %s, Age: %d", name, age
);

// Output: Name: John, Age: 22
```

Common format specifiers:

| Specifier | Meaning                              |
| --------- | ------------------------------------ |
| `%s`      | String                               |
| `%d`      | Integer                              |
| `%f`      | Floating-point                       |
| `%c`      | Character                            |
| `%b`      | Boolean                              |
| `%n`      | Platform-specific newline            |
| `%.2f`    | Floating-point with 2 decimal places |

## **43.&#x20;**`String.copyValueOf()`

Creates a String from a character array. Similar to `String.valueOf(char[])`.

```
char[] arr = {'J', 'a', 'v', 'a'};

String s = String.copyValueOf(arr);

// Output: Java
```

You can also specify a range:

```
char[] arr = {'H', 'e', 'l', 'l', 'o'};

String s = String.copyValueOf(arr, 1, 3);

// Output: ell
```

## **44.&#x20;**`String.intern()`

Already covered above, but remember its important use: it allows String objects with equal content to share the canonical String pool reference.

```
String a = new String("Java");
String b = a.intern();
String c = "Java";

System.out.println(b == c);

// Output: true
```

# **4. COMMON FUNCTIONS – String and StringBuilder**

These are operations you'll commonly use with both classes.

| Operation         | String                | StringBuilder                 |
| ----------------- | --------------------- | ----------------------------- |
| Get length        | `s.length()`          | `sb.length()`                 |
| Get character     | `s.charAt(0)`         | `sb.charAt(0)`                |
| Extract substring | `s.substring(1, 3)`   | `sb.substring(1, 3)`          |
| Find index        | `s.indexOf("a")`      | `sb.indexOf("a")`             |
| Find last index   | `s.lastIndexOf("a")`  | `sb.lastIndexOf("a")`         |
| Replace           | `s.replace("a", "b")` | `sb.replace(0, 2, "Hi")`      |
| Get characters    | `s.toCharArray()`     | `sb.toString().toCharArray()` |
| Check empty       | `s.isEmpty()`         | `sb.isEmpty()`                |
| Convert to String | Already a String      | `sb.toString()`               |
| Append            | `s.concat("Hi")`      | `sb.append("Hi")`             |

Note: `StringBuilder.replace()` uses index ranges, whereas `String.replace()` replaces matching characters or sequences.

# **5. STRINGBUILDER – Essential Methods**

You asked to keep this separate, so here's a compact reference.

## **1.&#x20;**`append()`

Adds content to the end of the StringBuilder.

```
StringBuilder sb = new StringBuilder("Hello");

sb.append(" Java");

// Hello Java
```

## **2.&#x20;**`insert()`

Inserts content at a specified index.

```
StringBuilder sb = new StringBuilder("Hello");

sb.insert(2, "Java");

// HeJavallo
```

## **3.&#x20;**`delete()`

Deletes characters between the specified start index (inclusive) and end index (exclusive).

```
StringBuilder sb = new StringBuilder("Hello");

sb.delete(1, 3);

// Hlo
```

## **4.&#x20;**`deleteCharAt()`

Deletes a character at a specified index.

```
StringBuilder sb = new StringBuilder("Hello");

sb.deleteCharAt(1);

// Hllo
```

## **5.&#x20;**`reverse()`

Reverses the entire StringBuilder.

```
StringBuilder sb = new StringBuilder("Hello");

sb.reverse();

// olleH
```

## **6.&#x20;**`setCharAt()`

Replaces a character at a specified index.

```
StringBuilder sb = new StringBuilder("Hello");

sb.setCharAt(0, 'Y');

// Yello
```

## **7.&#x20;**`setLength()`

Changes the length of the StringBuilder. If increased, new positions are filled with null characters (`'\u0000'`).

```
StringBuilder sb = new StringBuilder("Hello");

sb.setLength(3);

// Hel
```

## **8.&#x20;**`capacity()`

Returns the current allocated capacity of the StringBuilder.

```
StringBuilder sb = new StringBuilder();

System.out.println(sb.capacity());

// Default capacity: 16
```

## **9.&#x20;**`ensureCapacity()`

Ensures that the StringBuilder has at least the specified capacity.

```
StringBuilder sb = new StringBuilder();

sb.ensureCapacity(100);
```

## **10.&#x20;**`substring()`

Returns a portion of the StringBuilder as a String. It does not modify the original StringBuilder.

```
StringBuilder sb = new StringBuilder("Programming");

String s = sb.substring(0, 7);

// Program
```

## **11.&#x20;**`indexOf()`

Returns the first occurrence index of a substring.

```
StringBuilder sb = new StringBuilder("banana");

System.out.println(sb.indexOf("na"));

// 2
```

## **12.&#x20;**`toString()`

Converts StringBuilder into an immutable String.

```
StringBuilder sb = new StringBuilder("Java");

String s = sb.toString();
```

# **6. String Conversion Tricks – Very Important for DSA**

These are not all separate String methods, but they're extremely useful in coding problems.

## **1. String to character array**

```
String s = "hello";

char[] arr = s.toCharArray();
```

## **2. Character array to String**

```
char[] arr = {'h', 'e', 'l', 'l', 'o'};

String s = new String(arr);
```

## **3. Integer to String**

```
int num = 123;

String s = String.valueOf(num);
```

Alternative:

```
String s = Integer.toString(num);
```

## **4. String to Integer**

```
String s = "123";

int num = Integer.parseInt(s);
```

## **5. String to Long**

```
String s = "123456789";

long num = Long.parseLong(s);
```

## **6. String to Double**

```
String s = "12.56";

double num = Double.parseDouble(s);
```

## **7. Character to Integer (ASCII / Unicode value)**

```
char ch = 'A';

int value = ch;

// Output: 65
```

## **8. Digit character to Integer**

This is particularly useful in LeetCode.

```
char ch = '7';

int num = ch - '0';

// Output: 7
```

## **9. Integer to Character digit**

```
int num = 7;

char ch = (char) (num + '0');

// Output: '7'
```

## **10. Check whether a character is a digit**

```
char ch = '7';

System.out.println(Character.isDigit(ch));

// true
```

## **11. Check whether a character is alphabetic**

```
char ch = 'A';

System.out.println(Character.isLetter(ch));

// true
```

## **12. Convert character to uppercase/lowercase**

```
char ch = 'a';

char upper = Character.toUpperCase(ch);
char lower = Character.toLowerCase('A');
```

# **7. Important Java String Concepts for Interviews**

| Concept         | What to remember                                                        |
| --------------- | ----------------------------------------------------------------------- |
| Immutability    | String cannot be modified after creation                                |
| String Pool     | Java maintains a pool of String literals                                |
| `==`            | Compares object references                                              |
| `equals()`      | Compares String contents                                                |
| `StringBuilder` | Mutable and efficient for repeated modifications                        |
| `StringBuffer`  | Mutable and synchronized (thread-safe)                                  |
| `substring()`   | End index is exclusive                                                  |
| `split()`       | Uses regular expressions                                                |
| `charAt()`      | Uses zero-based indexing                                                |
| `length()`      | Returns number of UTF-16 code units, not necessarily Unicode characters |

## **String comparison:&#x20;**`==`**&#x20;vs&#x20;**`equals()`

```
String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);      // false
System.out.println(a.equals(b)); // true
```

Why?

- `==` checks whether both references point to the same object.
- `equals()` checks whether their contents are equal.

## **String immutability**

```
String s = "Hello";

s.concat(" Java");

System.out.println(s);

// Hello
```

Why didn't it change?

Because `concat()` creates a new String.

Correct:

```
s = s.concat(" Java");

System.out.println(s);

// Hello Java
```

# **8. Quick Revision – Most Important String Methods**

| Method               | Purpose                                  |
| -------------------- | ---------------------------------------- |
| `length()`           | Get String length                        |
| `charAt()`           | Get character at index                   |
| `substring()`        | Extract part of String                   |
| `equals()`           | Compare String contents                  |
| `equalsIgnoreCase()` | Compare ignoring case                    |
| `compareTo()`        | Lexicographical comparison               |
| `contains()`         | Check substring existence                |
| `indexOf()`          | Find first occurrence                    |
| `lastIndexOf()`      | Find last occurrence                     |
| `toCharArray()`      | Convert String to char array             |
| `startsWith()`       | Check prefix                             |
| `endsWith()`         | Check suffix                             |
| `isEmpty()`          | Check empty String                       |
| `isBlank()`          | Check empty/whitespace String            |
| `replace()`          | Replace characters/sequences             |
| `split()`            | Split String                             |
| `trim()`             | Remove basic leading/trailing whitespace |
| `strip()`            | Remove Unicode whitespace                |
| `toLowerCase()`      | Convert to lowercase                     |
| `toUpperCase()`      | Convert to uppercase                     |
| `matches()`          | Regex matching                           |
| `valueOf()`          | Convert value to String                  |
| `String.join()`      | Join Strings                             |
| `String.format()`    | Format Strings                           |
| `repeat()`           | Repeat String                            |
| `chars()`            | Get character stream                     |
| `codePoints()`       | Get Unicode code-point stream            |

**A small placement tip:** For String-based DSA problems, particularly master `charAt()`, `substring()`, `toCharArray()`, `indexOf()`, `equals()`, `split()`, `StringBuilder.append()`, `reverse()`, and `setCharAt()`.

These will cover a large portion of the String operations you'll encounter.