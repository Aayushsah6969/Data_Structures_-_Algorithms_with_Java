# **Java ArrayList Cheat Sheet**

`ArrayList` is one of the most frequently used Java collections in DSA and LeetCode.

Think of an `ArrayList` as a **dynamic array**: unlike a normal array, it can grow or shrink automatically.

```
ArrayList<Integer> list = new ArrayList<>();
```

Let's cover the functions in categories: **Very Important → Important → Good to Know**.

# **1. Creating an ArrayList**

```
import java.util.*;

ArrayList<Integer> list = new ArrayList<>();
```

Different ways to initialize:

```
ArrayList<Integer> list1 = new ArrayList<>();

ArrayList<String> list2 = new ArrayList<>();

ArrayList<Integer> list3 = new ArrayList<>(Arrays.asList(10, 20, 30));

ArrayList<Integer> list4 = new ArrayList<>(List.of(10, 20, 30));
```

Note:

- `List.of()` requires Java 9 or later.
- `List.of()` creates an unmodifiable list. Here, we wrap it in `ArrayList` to get a modifiable list.

# **2. Very Important Functions**

These are the functions you'll use most frequently in DSA.

| Function        | Purpose                    | Example                |
| --------------- | -------------------------- | ---------------------- |
| `add()`         | Adds an element            | `list.add(10)`         |
| `get()`         | Gets element at index      | `list.get(0)`          |
| `set()`         | Updates an element         | `list.set(0, 50)`      |
| `remove()`      | Removes element            | `list.remove(0)`       |
| `size()`        | Returns number of elements | `list.size()`          |
| `contains()`    | Checks if element exists   | `list.contains(10)`    |
| `isEmpty()`     | Checks if list is empty    | `list.isEmpty()`       |
| `clear()`       | Removes all elements       | `list.clear()`         |
| `indexOf()`     | First occurrence index     | `list.indexOf(10)`     |
| `lastIndexOf()` | Last occurrence index      | `list.lastIndexOf(10)` |

### **A.&#x20;**`add()`

Adds an element at the end.

```
ArrayList<Integer> list = new ArrayList<>();

list.add(10);
list.add(20);
list.add(30);

// [10, 20, 30]
```

You can also insert at a particular index:

```
list.add(1, 15);

// [10, 15, 20, 30]
```

### **B.&#x20;**`get()`

Retrieves an element using its index.

```
int x = list.get(0);

System.out.println(x); // 10
```

### **C.&#x20;**`set()`

Updates an existing element.

```
list.set(0, 100);

// [100, 15, 20, 30]
```

### **D.&#x20;**`remove()`

There are two important versions.

**Remove using index:**

```
list.remove(1);
```

**Remove using value:**

```
list.remove(Integer.valueOf(20));
```

Important Java trap

For `ArrayList<Integer>`, this:

```
list.remove(2);
```

removes the element at index `2`, NOT the integer value `2`.

To remove the value `2`, use:

```
list.remove(Integer.valueOf(2));
```

### **E.&#x20;**`size()`

Returns the number of elements.

```
System.out.println(list.size());
```

Remember:

- Array: `arr.length`
- String: `str.length()`
- ArrayList: `list.size()`

### **F.&#x20;**`contains()`

Checks whether an element exists.

```
System.out.println(list.contains(20)); // true or false
```

### **G.&#x20;**`isEmpty()`

```
if (list.isEmpty()) {
    System.out.println("List is empty");
}
```

### **H.&#x20;**`clear()`

```
list.clear();

// []
```

### **I.&#x20;**`indexOf()`**&#x20;and&#x20;**`lastIndexOf()`

```
ArrayList<Integer> list = new ArrayList<>(
    Arrays.asList(10, 20, 10, 30)
);

System.out.println(list.indexOf(10));     // 0
System.out.println(list.lastIndexOf(10)); // 2
```

If the element is not found, these return `-1`.

# **3. Iterating Through an ArrayList**

You should know all three approaches.

### **A. Normal for loop**

```
for (int i = 0; i < list.size(); i++) {
    System.out.println(list.get(i));
}
```

Useful when you need the index.

### **B. Enhanced for loop**

```
for (int num : list) {
    System.out.println(num);
}
```

Useful when you only need the values.

### **C. Iterator**

```
Iterator<Integer> it = list.iterator();

while (it.hasNext()) {
    System.out.println(it.next());
}
```

Useful when you need to remove elements safely while iterating:

```
Iterator<Integer> it = list.iterator();

while (it.hasNext()) {
    if (it.next() % 2 == 0) {
        it.remove();
    }
}
```

# **4. Important Functions**

| Function       | Purpose                                        |
| -------------- | ---------------------------------------------- |
| `addAll()`     | Adds all elements from another collection      |
| `removeAll()`  | Removes elements present in another collection |
| `retainAll()`  | Keeps only common elements                     |
| `removeIf()`   | Removes elements matching a condition          |
| `subList()`    | Gets a view of a range                         |
| `toArray()`    | Converts list to an array                      |
| `forEach()`    | Performs an operation on each element          |
| `sort()`       | Sorts the list                                 |
| `replaceAll()` | Replaces every element using an operation      |

### **A.&#x20;**`addAll()`

```
ArrayList<Integer> a = new ArrayList<>(
    Arrays.asList(10, 20)
);

ArrayList<Integer> b = new ArrayList<>(
    Arrays.asList(30, 40)
);

a.addAll(b);

// a = [10, 20, 30, 40]
```

### **B.&#x20;**`removeAll()`

Removes all elements from one list that are also present in another.

```
ArrayList<Integer> a = new ArrayList<>(
    Arrays.asList(10, 20, 30, 40)
);

ArrayList<Integer> b = new ArrayList<>(
    Arrays.asList(20, 40)
);

a.removeAll(b);

// a = [10, 30]
```

### **C.&#x20;**`retainAll()`

Keeps only common elements.

```
a.retainAll(b);
```

### **D.&#x20;**`removeIf()`

Removes elements based on a condition.

```
ArrayList<Integer> list = new ArrayList<>(
    Arrays.asList(1, 2, 3, 4, 5, 6)
);

list.removeIf(num -> num % 2 == 0);

// [1, 3, 5]
```

### **E.&#x20;**`subList()`

Returns a view of a portion of the list.

```
ArrayList<Integer> list = new ArrayList<>(
    Arrays.asList(10, 20, 30, 40, 50)
);

List<Integer> sub = list.subList(1, 4);

// [20, 30, 40]
```

The ending index is exclusive.

Important: `subList()` returns a view backed by the original list, not an independent copy. Structural changes to either can affect the other or invalidate the view.

### **F.&#x20;**`toArray()`

Converts an ArrayList to an array.

```
Integer[] arr = list.toArray(new Integer[0]);
```

For a primitive `int[]`, use a stream:

```
int[] arr = list.stream()
                .mapToInt(Integer::intValue)
                .toArray();
```

### **G.&#x20;**`sort()`

Ascending order:

```
list.sort(Comparator.naturalOrder());
```

Descending order:

```
list.sort(Comparator.reverseOrder());
```

You can also use:

```
Collections.sort(list);
Collections.sort(list, Collections.reverseOrder());
```

### **H.&#x20;**`replaceAll()`

Modifies every element based on a function.

```
list.replaceAll(num -> num * 2);
```

For `[1, 2, 3]`, the result is `[2, 4, 6]`.

# **5. ArrayList with Different Data Types**

### **Integer**

```
ArrayList<Integer> list = new ArrayList<>();
```

### **String**

```
ArrayList<String> names = new ArrayList<>();

names.add("A");
names.add("B");
```

### **Character**

```
ArrayList<Character> chars = new ArrayList<>();
```

### **Double**

```
ArrayList<Double> prices = new ArrayList<>();
```

### **Custom objects**

```
ArrayList<TreeNode> nodes = new ArrayList<>();
```

Remember: Java collections use wrapper classes (`Integer`, `Double`, `Character`) rather than primitive types (`int`, `double`, `char`).

# **6. ArrayList of ArrayList — 2D Lists**

Very useful in graph problems, matrix problems and storing answers.

### **Declaration**

```
ArrayList<ArrayList<Integer>> list = new ArrayList<>();
```

### **Adding rows**

```
list.add(new ArrayList<>());
list.add(new ArrayList<>());
```

### **Adding values**

```
list.get(0).add(10);
list.get(0).add(20);

list.get(1).add(30);
```

Result:

```
[
  [10, 20],
  [30]
]
```

### **Accessing values**

```
int x = list.get(0).get(1);

// 20
```

### **Iterating**

```
for (int i = 0; i < list.size(); i++) {

    for (int j = 0; j < list.get(i).size(); j++) {

        System.out.print(list.get(i).get(j) + " ");
    }

    System.out.println();
}
```

### **Common LeetCode pattern: returning a list of lists**

```
class Solution {
    public List<List<Integer>> someMethod() {

        List<List<Integer>> result = new ArrayList<>();

        List<Integer> row = new ArrayList<>();
        row.add(1);
        row.add(2);

        result.add(row);

        return result;
    }
}
```

# **7. ArrayList vs Array**

| Feature           | Array                  | ArrayList         |
| ----------------- | ---------------------- | ----------------- |
| Size              | Fixed                  | Dynamic           |
| Access element    | `arr[i]`               | `list.get(i)`     |
| Update element    | `arr[i] = x`           | `list.set(i, x)`  |
| Length            | `arr.length`           | `list.size()`     |
| Add element       | Not directly supported | `list.add(x)`     |
| Remove element    | Not directly supported | `list.remove(i)`  |
| Stores primitives | Yes                    | No, uses wrappers |

# **8. Time Complexity Cheat Sheet**

Let `n` be the number of elements.

| Operation           | Time Complexity |
| ------------------- | --------------- |
| `get(index)`        | O(1)            |
| `set(index, value)` | O(1)            |
| `add(value)` at end | Amortized O(1)  |
| `add(index, value)` | O(n)            |
| `remove(index)`     | O(n)            |
| `remove(value)`     | O(n)            |
| `contains(value)`   | O(n)            |
| `indexOf(value)`    | O(n)            |
| `size()`            | O(1)            |
| `clear()`           | O(n)            |
| `sort()`            | O(n log n)      |

# **9. Quick Revision — Most Used Functions**

```
ArrayList<Integer> list = new ArrayList<>();

list.add(10);                   // Add element
list.add(1, 20);                // Add at index
list.get(0);                    // Get element
list.set(0, 50);                // Update element
list.remove(0);                 // Remove by index
list.remove(Integer.valueOf(20)); // Remove by value
list.size();                    // Number of elements
list.contains(10);              // Check existence
list.isEmpty();                 // Check empty
list.indexOf(10);               // First occurrence
list.lastIndexOf(10);           // Last occurrence
list.addAll(otherList);         // Add another list
list.removeAll(otherList);      // Remove matching elements
list.retainAll(otherList);      // Keep common elements
list.removeIf(x -> x % 2 == 0); // Remove using condition
list.sort(Comparator.naturalOrder()); // Sort
list.clear();                   // Remove everything
```

## **10. What to Master for DSA**

Must master

1. `add()`
2. `get()`
3. `set()`
4. `remove()`
5. `size()`
6. `contains()`
7. `isEmpty()`
8. `addAll()`
9. `sort()`
10. Iterating using loops

Important for intermediate problems

1. `removeIf()`
2. `subList()`
3. `toArray()`
4. `retainAll()`
5. `removeAll()`
6. Nested ArrayLists

**My advice:** For DSA, pay special attention to `ArrayList<Integer>` and `ArrayList<ArrayList<Integer>>`. You'll encounter them constantly in tree traversals, graph adjacency lists, backtracking, and problems where you return multiple answers.