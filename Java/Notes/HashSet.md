# **Java HashSet Cheat Sheet**

`HashSet` is an important Java Collection for DSA problems involving **duplicates, unique elements, searching, and fast lookups**.

Think of a `HashSet` as a collection that stores only unique elements.

For example:

```
HashSet<Integer> set = new HashSet<>();

set.add(10);
set.add(20);
set.add(10);
set.add(30);

System.out.println(set); // [10, 20, 30] (order not guaranteed)
```

Notice:

- Duplicate `10` is automatically ignored.
- Elements are not stored in insertion order.
- You cannot access elements using an index.

# **1. Creating a HashSet**

First, import the collection:

```
import java.util.*;
```

### **Different ways to create a HashSet**

```
HashSet<Integer> set1 = new HashSet<>();

HashSet<String> set2 = new HashSet<>();

HashSet<Integer> set3 = new HashSet<>(Arrays.asList(10, 20, 30));
```

You can also initialize from another collection:

```
ArrayList<Integer> list = new ArrayList<>(
    Arrays.asList(10, 20, 30, 10)
);

HashSet<Integer> set = new HashSet<>(list);

// [10, 20, 30] (order not guaranteed)
```

# **2. Very Important HashSet Functions**

These are the methods you'll use most frequently in DSA.

| Function     | Purpose                       | Example            |
| ------------ | ----------------------------- | ------------------ |
| `add()`      | Adds an element               | `set.add(10)`      |
| `contains()` | Checks whether element exists | `set.contains(10)` |
| `remove()`   | Removes an element            | `set.remove(10)`   |
| `size()`     | Returns number of elements    | `set.size()`       |
| `isEmpty()`  | Checks if set is empty        | `set.isEmpty()`    |
| `clear()`    | Removes all elements          | `set.clear()`      |

### **A.&#x20;**`add()`

Adds an element to the HashSet.

```
HashSet<Integer> set = new HashSet<>();

set.add(10);
set.add(20);
set.add(30);
set.add(10);

System.out.println(set.size()); // 3
```

**Important:** `add()` returns a boolean.

- `true` → Element was added.
- `false` → Element already existed.

```
System.out.println(set.add(40)); // true
System.out.println(set.add(10)); // false
```

### **B.&#x20;**`contains()`

Checks whether an element exists.

```
HashSet<Integer> set = new HashSet<>();

set.add(10);
set.add(20);

System.out.println(set.contains(10)); // true
System.out.println(set.contains(50)); // false
```

### **C.&#x20;**`remove()`

Removes an element.

```
set.remove(10);
```

It also returns a boolean:

```
System.out.println(set.remove(20)); // true
System.out.println(set.remove(50)); // false
```

### **D.&#x20;**`size()`

Returns the number of unique elements.

```
System.out.println(set.size());
```

### **E.&#x20;**`isEmpty()`

```
if (set.isEmpty()) {
    System.out.println("Set is empty");
}
```

### **F.&#x20;**`clear()`

Removes all elements.

```
set.clear();
```

# **3. Iterating Through a HashSet**

Since HashSet does not have indexes, you cannot use:

```
set.get(0); // Not supported
```

Instead, use these approaches.

### **A. Enhanced for loop**

```
HashSet<Integer> set = new HashSet<>();

set.add(10);
set.add(20);
set.add(30);

for (int num : set) {
    System.out.println(num);
}
```

### **B. Iterator**

```
Iterator<Integer> it = set.iterator();

while (it.hasNext()) {
    System.out.println(it.next());
}
```

### **C. forEach()**

```
set.forEach(num -> System.out.println(num));
```

Remember: iteration order is not guaranteed.

# **4. Important HashSet Operations**

Java provides useful methods for comparing and combining sets.

| Function        | Purpose                                        |
| --------------- | ---------------------------------------------- |
| `addAll()`      | Adds all elements from another collection      |
| `removeAll()`   | Removes elements present in another collection |
| `retainAll()`   | Keeps only common elements                     |
| `containsAll()` | Checks whether all elements exist              |
| `removeIf()`    | Removes elements matching a condition          |
| `toArray()`     | Converts set into an array                     |

### **A.&#x20;**`addAll()`

Combines two sets.

```
HashSet<Integer> set1 = new HashSet<>(
    Arrays.asList(10, 20, 30)
);

HashSet<Integer> set2 = new HashSet<>(
    Arrays.asList(30, 40, 50)
);

set1.addAll(set2);

// {10, 20, 30, 40, 50}
```

This performs a **union** operation.

### **B.&#x20;**`retainAll()`

Keeps only common elements.

```
set1.retainAll(set2);

// Common elements: {30}
```

This performs an **intersection** operation.

### **C.&#x20;**`removeAll()`

Removes all elements that are present in another collection.

```
set1.removeAll(set2);
```

This performs a set difference operation.

### **D.&#x20;**`containsAll()`

Checks whether one set contains all elements of another.

```
HashSet<Integer> set1 = new HashSet<>(
    Arrays.asList(10, 20, 30, 40)
);

HashSet<Integer> set2 = new HashSet<>(
    Arrays.asList(10, 20)
);

System.out.println(set1.containsAll(set2)); // true
```

### **E.&#x20;**`removeIf()`

Removes elements based on a condition.

```
HashSet<Integer> set = new HashSet<>(
    Arrays.asList(1, 2, 3, 4, 5, 6)
);

set.removeIf(num -> num % 2 == 0);

// {1, 3, 5}
```

### **F.&#x20;**`toArray()`

Converts HashSet into an array.

```
Integer[] arr = set.toArray(new Integer[0]);
```

# **5. HashSet with Different Data Types**

### **Integer**

```
HashSet<Integer> set = new HashSet<>();
```

### **String**

```
HashSet<String> names = new HashSet<>();

names.add("Alice");
names.add("Bob");
names.add("Alice");

// Only Alice and Bob
```

### **Character**

```
HashSet<Character> chars = new HashSet<>();
```

Useful for checking duplicate characters in a string:

```
String s = "programming";

HashSet<Character> set = new HashSet<>();

for (char ch : s.toCharArray()) {
    set.add(ch);
}

System.out.println(set.size());
```

### **Custom objects**

```
HashSet<TreeNode> nodes = new HashSet<>();
```

Note: For custom classes, duplicate detection depends on how `equals()` and `hashCode()` are implemented. For `TreeNode`, two separate objects with the same `val` are generally treated as different objects unless equality is overridden.

# **6. HashSet vs ArrayList vs HashMap**

| Feature      | ArrayList       | HashSet             | HashMap               |
| ------------ | --------------- | ------------------- | --------------------- |
| Stores       | Elements        | Unique elements     | Key-value pairs       |
| Duplicates   | Allowed         | Not allowed         | Keys cannot duplicate |
| Index access | Yes             | No                  | No                    |
| Order        | Insertion order | No guaranteed order | No guaranteed order   |
| Search       | O(n)            | Average O(1)        | Average O(1) by key   |
| Add          | `add()`         | `add()`             | `put()`               |

### **When should you use HashSet?**

Use HashSet when:

- You want to remove duplicates.
- You want to check whether an element exists quickly.
- You want to track visited elements.
- You want to find common or unique elements.
- You want to detect repeated elements.

# **7. Time Complexity Cheat Sheet**

Let `n` be the number of elements.

| Operation       | Average Time Complexity |
| --------------- | ----------------------- |
| `add()`         | O(1)                    |
| `contains()`    | O(1)                    |
| `remove()`      | O(1)                    |
| `size()`        | O(1)                    |
| `isEmpty()`     | O(1)                    |
| `clear()`       | O(n)                    |
| `addAll()`      | O(m), approximately     |
| `containsAll()` | O(m), approximately     |
| Iteration       | O(n)                    |

Here, `m` is the size of the collection being processed.

**Important:** HashSet operations are average O(1), not guaranteed O(1). Hash collisions can make operations slower.

# **8. Common DSA Patterns Using HashSet**

These are especially important for LeetCode.

### **Pattern 1: Remove duplicates from an array**

```
int[] arr = {1, 2, 2, 3, 4, 4};

HashSet<Integer> set = new HashSet<>();

for (int num : arr) {
    set.add(num);
}
```

Now the set contains only unique elements.

### **Pattern 2: Detect duplicates**

```
int[] arr = {1, 2, 3, 4, 2};

HashSet<Integer> set = new HashSet<>();

for (int num : arr) {

    if (set.contains(num)) {
        System.out.println("Duplicate found");
        break;
    }

    set.add(num);
}
```

You can simplify this using the return value of `add()`:

```
for (int num : arr) {
    if (!set.add(num)) {
        System.out.println("Duplicate found");
        break;
    }
}
```

### **Pattern 3: Find common elements**

```
int[] arr1 = {1, 2, 3, 4};
int[] arr2 = {3, 4, 5, 6};

HashSet<Integer> set = new HashSet<>();

for (int num : arr1) {
    set.add(num);
}

for (int num : arr2) {
    if (set.contains(num)) {
        System.out.println(num);
    }
}
```

### **Pattern 4: Track visited nodes in graphs**

```
HashSet<Integer> visited = new HashSet<>();

if (!visited.contains(node)) {
    visited.add(node);

    // Process node
}
```

For graphs with integer node IDs from `0` to `n-1`, a boolean array can also be more efficient:

```
boolean[] visited = new boolean[n];
```

### **Pattern 5: Find the first repeated character**

```
String s = "programming";

HashSet<Character> set = new HashSet<>();

for (char ch : s.toCharArray()) {

    if (set.contains(ch)) {
        System.out.println(ch);
        break;
    }

    set.add(ch);
}
```

# **9. HashSet Internals — How Does It Work?**

This is worth understanding because it explains why HashSet searching is fast.

Internally, Java's `HashSet` uses a `HashMap`.

When you write:

```
HashSet<Integer> set = new HashSet<>();

set.add(10);
```

Java internally stores the element as a key in a HashMap.

Conceptually:

```
HashSet
   |
   v
HashMap
   |
   v
Key = 10
Value = PRESENT (dummy object)
```

When you add an element:

1. Java calculates its `hashCode()`.
2. It uses the hash to find a storage location.
3. If another element is already there, Java checks equality using `equals()`.
4. If the element already exists, it does not add a duplicate.

### **Important concepts**

- `hashCode()` helps locate an element.
- `equals()` checks whether two objects are equal.
- If two objects are equal according to `equals()`, they must have the same `hashCode()`.
- Different objects can have the same hash code. This is called a collision.

For normal DSA problems using `Integer`, `String`, and `Character`, Java already handles these methods appropriately.

# **10. Quick Revision — Must Remember**

```
HashSet<Integer> set = new HashSet<>();

set.add(10);                 // Add element
set.contains(10);            // Check existence
set.remove(10);              // Remove element
set.size();                  // Number of elements
set.isEmpty();               // Check empty
set.clear();                 // Remove everything

set.addAll(otherSet);        // Union
set.retainAll(otherSet);     // Intersection
set.removeAll(otherSet);     // Difference
set.containsAll(otherSet);   // Check subset
set.removeIf(x -> x % 2 == 0); // Remove using condition

Integer[] arr = set.toArray(new Integer[0]);
```

# **11. What to Master for DSA**

Must master

1. `add()`
2. `contains()`
3. `remove()`
4. `size()`
5. `isEmpty()`
6. `addAll()`
7. `retainAll()`
8. Iterating through a HashSet
9. Using `add()` to detect duplicates.

Important next level

1. `removeAll()`
2. `containsAll()`
3. `removeIf()`
4. `hashCode()` and `equals()`
5. HashSet for graph traversal and visited tracking.

**My recommendation:** Before moving to HashMap, practise these three problems:

- Contains Duplicate — understand `add()` and `contains()`.
- Intersection of Two Arrays — understand set intersection.
- Longest Consecutive Sequence — understand how HashSet can optimize searching.

The third one is especially valuable because it teaches you how to move from a brute-force solution to an efficient O(n) average-time solution.