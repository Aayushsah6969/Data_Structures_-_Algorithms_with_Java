# **Java HashMap Cheat Sheet**

A `HashMap` is one of the most important Java collections for DSA and LeetCode.

Think of it like a dictionary:

- **Key** → the word you're searching for.
- **Value** → the meaning associated with that word.

For example:

| Key      | Value |
| -------- | ----- |
| "Apple"  | 10    |
| "Banana" | 20    |
| "Mango"  | 30    |

You use the key to quickly access its value.

## **1. Creating a HashMap**

```
import java.util.*;

HashMap<Integer, String> map = new HashMap<>();
```

Syntax:

```
HashMap<KeyType, ValueType> map = new HashMap<>();
```

Examples:

```
HashMap<Integer, Integer> map = new HashMap<>();
HashMap<String, Integer> map = new HashMap<>();
HashMap<Character, Integer> map = new HashMap<>();
HashMap<String, String> map = new HashMap<>();
```

**Important:**

- Keys must be unique.
- Values can be duplicated.
- One `null` key is allowed.
- Multiple `null` values are allowed.
- HashMap does not guarantee insertion order.

## **2. Most Important HashMap Methods**

Let's use this map:

```
HashMap<String, Integer> map = new HashMap<>();
```

| Method                       | Purpose                    |
| ---------------------------- | -------------------------- |
| `put(key, value)`            | Add or update an entry     |
| `get(key)`                   | Get value using key        |
| `getOrDefault(key, default)` | Get value or fallback      |
| `containsKey(key)`           | Check whether key exists   |
| `containsValue(value)`       | Check whether value exists |
| `remove(key)`                | Remove an entry            |
| `size()`                     | Number of entries          |
| `isEmpty()`                  | Check if empty             |
| `clear()`                    | Remove everything          |
| `putIfAbsent(key, value)`    | Add only if key is absent  |
| `replace(key, value)`        | Update an existing key     |

### **A.&#x20;**`put()`

Adds a key-value pair. If the key already exists, its value gets updated.

```
map.put("Apple", 10);
map.put("Banana", 20);

map.put("Apple", 50);
```

Result:

```
{Apple=50, Banana=20}
```

### **B.&#x20;**`get()`

Retrieves the value associated with a key.

```
System.out.println(map.get("Apple"));  // 50
```

If the key doesn't exist, it returns `null`.

### **C.&#x20;**`getOrDefault()`**&#x20;**

Very important

Returns the value if the key exists; otherwise, returns the default value.

```
System.out.println(map.getOrDefault("Apple", 0));  // 50
System.out.println(map.getOrDefault("Mango", 0));  // 0
```

This is extremely useful in frequency-counting problems.

### **D.&#x20;**`containsKey()`

```
map.containsKey("Apple");  // true
map.containsKey("Mango");  // false
```

### **E.&#x20;**`remove()`

```
map.remove("Apple");
```

Removes the key and its associated value.

### **F.&#x20;**`putIfAbsent()`

```
map.putIfAbsent("Apple", 100);
```

Adds the entry only if the key is absent (or currently mapped to `null`).

## **3. Iterating Through a HashMap**

You should know these three approaches.

### **A. Using&#x20;**`keySet()`

Iterate through all keys.

```
for (String key : map.keySet()) {
    System.out.println(key);
}
```

### **B. Using&#x20;**`values()`

Iterate through all values.

```
for (int value : map.values()) {
    System.out.println(value);
}
```

### **C. Using&#x20;**`entrySet()`**&#x20;**

Best for key + value

Iterate through both keys and values.

```
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(entry.getKey());
    System.out.println(entry.getValue());
}
```

Remember:

- `keySet()` → keys only.
- `values()` → values only.
- `entrySet()` → both key and value.

## **4. Frequency Counting — The Most Important DSA Pattern**

This is probably the biggest reason you'll use HashMap in coding problems.

**Problem:** Given an array, count how many times each number appears.

```
int[] arr = {1, 2, 2, 3, 1, 1, 4};

HashMap<Integer, Integer> map = new HashMap<>();

for (int num : arr) {
    map.put(num, map.getOrDefault(num, 0) + 1);
}
```

Output:

```
{
    1 = 3,
    2 = 2,
    3 = 1,
    4 = 1
}
```

### **Understand this line carefully**

```
map.put(num, map.getOrDefault(num, 0) + 1);
```

Let's break it down:

Suppose `num = 2`.

1. `map.getOrDefault(2, 0)` → returns `0` initially.
2. Add `1` → `0 + 1 = 1`.
3. `map.put(2, 1)` → store frequency 1.

When `2` appears again:

1. `map.getOrDefault(2, 0)` → returns `1`.
2. Add `1` → `1 + 1 = 2`.
3. `map.put(2, 2)` → update frequency to 2.

That's how frequency counting works!

## **5. Other Useful DSA Patterns**

### **A. Character frequency**

```
String s = "banana";

HashMap<Character, Integer> map = new HashMap<>();

for (char ch : s.toCharArray()) {
    map.put(ch, map.getOrDefault(ch, 0) + 1);
}
```

Result:

```
b = 1
a = 3
n = 2
```

### **B. Check duplicates**

```
int[] arr = {1, 2, 3, 2};

HashMap<Integer, Integer> map = new HashMap<>();

for (int num : arr) {
    if (map.containsKey(num)) {
        System.out.println("Duplicate found");
        break;
    }

    map.put(num, 1);
}
```

For this specific task, a `HashSet` is actually simpler. Use a HashMap when you also need associated information, such as frequency or index.

### **C. Store element and its index**

```
int[] arr = {4, 7, 2, 9};

HashMap<Integer, Integer> map = new HashMap<>();

for (int i = 0; i < arr.length; i++) {
    map.put(arr[i], i);
}
```

Result:

```
4 = 0
7 = 1
2 = 2
9 = 3
```

This pattern is useful in problems like Two Sum.

### **D. Count frequencies and find an element**

```
for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
    if (entry.getValue() > 1) {
        System.out.println(entry.getKey());
    }
}
```

## **6. Advanced but Useful Methods**

| Method                   | What it does                            |
| ------------------------ | --------------------------------------- |
| `keySet()`               | Returns all keys                        |
| `values()`               | Returns all values                      |
| `entrySet()`             | Returns all key-value pairs             |
| `putAll(map2)`           | Copies entries from another map         |
| `remove(key, value)`     | Removes only if both match              |
| `replace(key, old, new)` | Replaces only if current value matches  |
| `computeIfAbsent()`      | Computes value if key is absent         |
| `computeIfPresent()`     | Computes value if key exists            |
| `merge()`                | Combines a value with an existing value |
| `forEach()`              | Iterates with a lambda                  |

### **Example:&#x20;**`merge()`

You can use it for frequency counting too:

```
for (int num : arr) {
    map.merge(num, 1, Integer::sum);
}
```

This means:

- If the key doesn't exist, insert `1`.
- If it exists, add `1` to its current value.

### **Example:&#x20;**`computeIfAbsent()`

Useful when storing lists inside a map:

```
HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

map.computeIfAbsent(1, k -> new ArrayList<>()).add(10);
map.computeIfAbsent(1, k -> new ArrayList<>()).add(20);
```

Result:

```
1 = [10, 20]
```

## **7. Time Complexity**

| Operation         | Average Time |
| ----------------- | ------------ |
| `put()`           | O(1)         |
| `get()`           | O(1)         |
| `remove()`        | O(1)         |
| `containsKey()`   | O(1)         |
| `containsValue()` | O(n)         |
| `size()`          | O(1)         |
| Iteration         | O(n)         |

HashMap operations are generally O(1) on average, which makes them extremely useful for optimizing brute-force solutions.

## **8. HashMap vs HashSet vs ArrayList**

| Feature            | ArrayList       | HashSet         | HashMap               |
| ------------------ | --------------- | --------------- | --------------------- |
| Stores             | Elements        | Unique elements | Key-value pairs       |
| Duplicates         | Allowed         | Not allowed     | Keys: no, values: yes |
| Index-based access | Yes             | No              | No                    |
| Search             | O(n)            | O(1) avg        | O(1) avg by key       |
| Ordering           | Insertion order | No guarantee    | No guarantee          |

## **9. LeetCode Problems to Practise**

Try these in order:

1. Two Sum — storing numbers and indices.
2. Contains Duplicate — HashSet vs HashMap.
3. Valid Anagram — character frequency.
4. First Unique Character in a String — frequency counting.
5. Top K Frequent Elements — frequency map.
6. Group Anagrams — HashMap with lists.

## **Quick Revision**

```
HashMap<Integer, Integer> map = new HashMap<>();

map.put(1, 100);                    // Add/update
map.get(1);                         // Get value
map.getOrDefault(2, 0);             // Get or default
map.containsKey(1);                 // Check key
map.containsValue(100);             // Check value
map.remove(1);                      // Remove
map.size();                         // Size
map.isEmpty();                      // Empty?
map.clear();                        // Clear
map.putIfAbsent(1, 100);             // Insert if absent

map.keySet();                       // All keys
map.values();                       // All values
map.entrySet();                     // All entries
```

**My recommendation:** Master these three patterns before moving to advanced HashMap problems:

1. Frequency counting: `getOrDefault()`
2. Storing indices: `put(value, index)`
3. Grouping elements: `computeIfAbsent()`

Once these click, a lot of LeetCode problems become much easier.