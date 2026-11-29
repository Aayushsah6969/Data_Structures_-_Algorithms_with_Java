# **Java Stack Cheat Sheet**

A **Stack** is a linear data structure that follows:

LIFO — Last In, First Out

Think of a stack of plates:

- You put a new plate on the top.
- You remove the plate from the top.
- You cannot directly remove a plate from the middle.

The last element inserted is the first one removed.

## **1. Creating a Stack in Java**

Java provides a built-in `Stack` class.

```
import java.util.*;

Stack<Integer> stack = new Stack<>();
```

You can create stacks of different types:

```
Stack<Integer> stack = new Stack<>();
Stack<String> stack = new Stack<>();
Stack<Character> stack = new Stack<>();
```

## **2. Most Important Stack Methods**

Let's understand the methods you'll use in DSA.

| Method          | Purpose                             |
| --------------- | ----------------------------------- |
| `push(value)`   | Add element to the top              |
| `pop()`         | Remove and return top element       |
| `peek()`        | Return top element without removing |
| `empty()`       | Check whether stack is empty        |
| `size()`        | Return number of elements           |
| `search(value)` | Search for an element               |

### **A.&#x20;**`push()`**&#x20;— Insert an element**

```
stack.push(10);
stack.push(20);
stack.push(30);
```

Stack after pushing 10, 20, 30

**30** TOP

20

10

### **B.&#x20;**`peek()`**&#x20;— See the top element**

```
System.out.println(stack.peek()); // 30
```

Important: `peek()` does not remove the element.

### **C.&#x20;**`pop()`**&#x20;— Remove the top element**

```
System.out.println(stack.pop()); // 30
```

Now the stack contains:

```
20  <- TOP
10
```

**Important:** Calling `pop()` or `peek()` on an empty stack throws `EmptyStackException`.

### **D.&#x20;**`empty()`**&#x20;— Check if stack is empty**

```
if (stack.empty()) {
    System.out.println("Stack is empty");
}
```

### **E.&#x20;**`size()`

```
System.out.println(stack.size());
```

### **F.&#x20;**`search()`

```
stack.search(10);
```

Returns the 1-based position from the top, or `-1` if not found.

For example, if the stack contains `[10, 20, 30]` (30 is on top), `search(20)` returns `2`.

## **3. Iterating Through a Stack**

You can iterate through a stack using a loop:

```
for (int num : stack) {
    System.out.println(num);
}
```

Note: This iterates from the bottom to the top, not in pop order.

If you want to process elements from the top, use a copy:

```
Stack<Integer> temp = new Stack<>();
temp.addAll(stack);

while (!temp.empty()) {
    System.out.println(temp.pop());
}
```

This preserves the original stack.

## **4. Stack Using&#x20;**`Deque`**&#x20;— Recommended Approach**

Although Java has a `Stack` class, modern Java code often prefers `ArrayDeque`.

```
Deque<Integer> stack = new ArrayDeque<>();
```

The methods are slightly different:

| Stack class | ArrayDeque  |
| ----------- | ----------- |
| `push(x)`   | `push(x)`   |
| `pop()`     | `pop()`     |
| `peek()`    | `peek()`    |
| `empty()`   | `isEmpty()` |
| `size()`    | `size()`    |

Example:

```
Deque<Integer> stack = new ArrayDeque<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.peek()); // 30
System.out.println(stack.pop());  // 30
System.out.println(stack.isEmpty());
```

**My recommendation:** Learn both, but prefer `Deque` with `ArrayDeque` for new Java implementations. It is generally faster and avoids some legacy design issues of `Stack`.

## **5. Important DSA Patterns Using Stack**

These are the patterns you should understand for LeetCode.

### **A. Reverse a String**

Idea: Push every character, then pop them one by one.

```
String s = "hello";
Stack<Character> stack = new Stack<>();

for (char ch : s.toCharArray()) {
    stack.push(ch);
}

StringBuilder result = new StringBuilder();

while (!stack.empty()) {
    result.append(stack.pop());
}

System.out.println(result); // olleh
```

### **B. Valid Parentheses**

Example:

```
Input:  "{[()]}"
Output: true
```

Core idea:

- When you see an opening bracket, push it.
- When you see a closing bracket, check the top.
- If it matches, pop.
- If it doesn't match, the string is invalid.
- At the end, the stack must be empty.

This is one of the most important stack problems.

### **C. Next Greater Element**

Example:

```
Array:  [2, 1, 5, 3]

Answer: [5, 5, -1, -1]
```

Core idea:

- For each element, find the first greater element to its right.
- A brute-force solution checks every element to the right.
- A **Monotonic Stack** can optimize this to O(n).

A monotonic stack maintains elements in increasing or decreasing order.

### **D. Undo / Backtracking**

Stacks are useful when you need to reverse recent operations:

- Browser back button
- Undo in text editors
- Expression evaluation
- DFS traversal
- Backtracking

## **6. Time Complexity**

| Operation  | Time Complexity |
| ---------- | --------------- |
| `push()`   | O(1) amortized  |
| `pop()`    | O(1)            |
| `peek()`   | O(1)            |
| `empty()`  | O(1)            |
| `size()`   | O(1)            |
| `search()` | O(n)            |

## **7. Stack vs Queue**

| Feature             | Stack        | Queue           |
| ------------------- | ------------ | --------------- |
| Principle           | LIFO         | FIFO            |
| Insert              | Top          | Rear            |
| Remove              | Top          | Front           |
| Java implementation | `ArrayDeque` | `ArrayDeque`    |
| Common use          | DFS, undo    | BFS, scheduling |

## **8. LeetCode Problems to Practise**

Try these in order:

1. Valid Parentheses — basic stack operations.
2. Min Stack — stack design.
3. Baseball Game — stack simulation.
4. Next Greater Element I — monotonic stack introduction.
5. Daily Temperatures — monotonic stack.
6. Largest Rectangle in Histogram — advanced stack problem.

## **Quick Revision**

```
// Using Stack
Stack<Integer> stack = new Stack<>();

stack.push(10);       // Insert
stack.push(20);

stack.peek();         // See top
stack.pop();          // Remove top
stack.empty();        // Check empty
stack.size();         // Get size

// Using ArrayDeque (recommended)
Deque<Integer> st = new ArrayDeque<>();

st.push(10);
st.peek();
st.pop();
st.isEmpty();
st.size();
```

**Three things to master first:**

1. `push()` — insert.
2. `pop()` — remove.
3. `peek()` — inspect the top.

Once these are clear, we'll move to **Monotonic Stack**, which is a very important pattern for medium and hard LeetCode problems.