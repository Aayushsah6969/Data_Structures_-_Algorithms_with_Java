# **Java Queue Cheat Sheet**

A **Queue** is a linear data structure that follows:

FIFO — First In, First Out

Think of people standing in a ticket counter queue:

- The first person to join gets served first.
- New people join at the back.
- People leave from the front.

Unlike a Stack (LIFO), a Queue follows FIFO.

## **1. Creating a Queue in Java**

Java provides the `Queue` interface. A common implementation is `ArrayDeque`.

```
import java.util.*;

Queue<Integer> queue = new ArrayDeque<>();
```

Other examples:

```
Queue<String> queue = new ArrayDeque<>();
Queue<Character> queue = new LinkedList<>();
```

**My recommendation:** Prefer `ArrayDeque` for a normal queue. It is generally more efficient than `LinkedList`.

## **2. Most Important Queue Methods**

| Method         | Purpose                         |
| -------------- | ------------------------------- |
| `offer(value)` | Insert at the rear              |
| `poll()`       | Remove and return front element |
| `peek()`       | View front element              |
| `add(value)`   | Insert at the rear              |
| `remove()`     | Remove front element            |
| `element()`    | View front element              |
| `isEmpty()`    | Check whether queue is empty    |
| `size()`       | Number of elements              |
| `clear()`      | Remove everything               |

Let's understand the important ones.

### **A.&#x20;**`offer()`**&#x20;— Insert an element**

```
Queue<Integer> queue = new ArrayDeque<>();

queue.offer(10);
queue.offer(20);
queue.offer(30);
```

Queue after inserting 10, 20, 30

**10**

FRONT

**20**

**30**

REAR

Removal happens from the front →

### **B.&#x20;**`peek()`**&#x20;— View the front element**

```
System.out.println(queue.peek()); // 10
```

It does not remove the element.

### **C.&#x20;**`poll()`**&#x20;— Remove the front element**

```
System.out.println(queue.poll()); // 10
```

Now the queue contains:

```
FRONT -> 20 -> 30 <- REAR
```

**Important:** `poll()` returns `null` if the queue is empty. This is different from `remove()`, which throws an exception.

### **D.&#x20;**`isEmpty()`**&#x20;and&#x20;**`size()`

```
queue.isEmpty(); // false
queue.size();    // 2
```

## **3. Difference Between Similar Methods**

Java has two sets of methods for inserting, removing and inspecting elements.

| Operation     | Exception-based | Special-value-based |
| ------------- | --------------- | ------------------- |
| Insert        | `add()`         | `offer()`           |
| Remove        | `remove()`      | `poll()`            |
| Inspect front | `element()`     | `peek()`            |

The special-value-based methods are often preferred because they handle failure without throwing an exception.

For example:

- `poll()` → returns `null` when empty.
- `peek()` → returns `null` when empty.
- `remove()` → throws an exception when empty.
- `element()` → throws an exception when empty.

## **4. Iterating Through a Queue**

```
for (int num : queue) {
    System.out.println(num);
}
```

This iterates from the front to the rear.

If you want to process elements in FIFO order while removing them:

```
while (!queue.isEmpty()) {
    int num = queue.poll();
    System.out.println(num);
}
```

Note: This empties the original queue.

## **5. Queue Using&#x20;**`LinkedList`

You can also implement a Queue using `LinkedList`.

```
Queue<Integer> queue = new LinkedList<>();

queue.offer(10);
queue.offer(20);
queue.offer(30);

System.out.println(queue.poll()); // 10
System.out.println(queue.peek()); // 20
```

Both `ArrayDeque` and `LinkedList` support Queue operations.

For normal DSA problems, prefer:

```
Queue<Integer> queue = new ArrayDeque<>();
```

## **6. Important DSA Patterns Using Queue**

### **A. Breadth-First Search (BFS)**

Very important

BFS is one of the biggest applications of Queue.

Suppose we have this graph:

Example graph — start BFS from node 1

BFS visits nodes level by level.

Traversal order:

```
1 → 2 → 3 → 4 → 5 → 6 → 7
```

Basic idea:

1. Add the starting node to the queue.
2. Remove the front node.
3. Visit its unvisited neighbours and add them to the queue.
4. Repeat until the queue is empty.

Java pattern:

```
Queue<Integer> queue = new ArrayDeque<>();
boolean[] visited = new boolean[n];

queue.offer(0);
visited[0] = true;

while (!queue.isEmpty()) {
    int node = queue.poll();

    for (int neighbour : graph[node]) {
        if (!visited[neighbour]) {
            visited[neighbour] = true;
            queue.offer(neighbour);
        }
    }
}
```

**Remember:** Mark a node visited when you enqueue it, not when you dequeue it. This prevents adding the same node multiple times.

### **B. Binary Tree Level Order Traversal**

Queue is essential for level-order traversal of binary trees.

Example:

```
        1
       / \
      2   3
     / \   \
    4   5   6
```

Output:

```
[[1], [2, 3], [4, 5, 6]]
```

Core idea:

- Add root to queue.
- Process all nodes currently in the queue.
- Add their children.
- Repeat for the next level.

### **C. Shortest Path in an Unweighted Graph**

BFS can find the shortest path in an unweighted graph because it explores nodes in increasing order of distance from the starting node.

### **D. Sliding Window Problems**

A Queue or Deque can help maintain elements in a moving window.

For example, finding the maximum element in every window of size `k` can be optimized using a **Monotonic Deque**.

## **7. Queue vs Stack**

| Feature             | Stack         | Queue           |
| ------------------- | ------------- | --------------- |
| Principle           | LIFO          | FIFO            |
| Insert              | Top           | Rear            |
| Remove              | Top           | Front           |
| Main methods        | `push`, `pop` | `offer`, `poll` |
| Java implementation | `ArrayDeque`  | `ArrayDeque`    |
| Common use          | DFS           | BFS             |

## **8. Time Complexity**

For a Queue implemented using `ArrayDeque`:

| Operation   | Time Complexity |
| ----------- | --------------- |
| `offer()`   | O(1) amortized  |
| `poll()`    | O(1) amortized  |
| `peek()`    | O(1)            |
| `isEmpty()` | O(1)            |
| `size()`    | O(1)            |
| Search      | O(n)            |

## **9. LeetCode Problems to Practise**

Try these in order:

1. Number of Recent Calls — basic Queue operations.
2. Implement Queue using Stacks — understand Queue internals.
3. Binary Tree Level Order Traversal — tree BFS.
4. Rotting Oranges — BFS on a grid.
5. 01 Matrix — multi-source BFS.
6. Sliding Window Maximum — advanced Monotonic Deque.

## **Quick Revision**

```
import java.util.*;

Queue<Integer> queue = new ArrayDeque<>();

queue.offer(10);      // Insert at rear
queue.offer(20);
queue.offer(30);

queue.peek();         // View front: 10
queue.poll();         // Remove front: 10

queue.isEmpty();      // Check empty
queue.size();         // Get size
queue.clear();        // Clear queue

while (!queue.isEmpty()) {
    System.out.println(queue.poll());
}
```

## **What you should understand before moving ahead**

- **Stack:** Last In, First Out (LIFO).
- **Queue:** First In, First Out (FIFO).
- **Deque:** Double-ended queue — insertion and removal from both ends.

My recommendation: Since you're learning Graphs and Trees, focus especially on **Queue + BFS**. It's one of the most frequently used combinations in DSA.