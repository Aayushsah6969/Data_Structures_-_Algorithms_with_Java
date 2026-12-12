# **Java Arrays – Complete Methods & Functions Cheat Sheet**

This is a placement-oriented reference covering Java's built-in array utilities, common array operations, conversions, searching, sorting, and useful tricks.

First, understand one important distinction:

- **Array:** Fixed-size data structure. Example: `int[] arr = new int[5];`
- **ArrayList:** Dynamic-size collection. Example: `ArrayList<Integer> list = new ArrayList<>();`
- **Arrays:** Java utility class (`java.util.Arrays`) containing static methods to work with arrays.

Import:

```
import java.util.*;
```

# **1. VERY IMPORTANT – Must Know**

These are the methods you'll frequently use in DSA and coding interviews.

## **1.&#x20;**`Arrays.sort()`

Sorts an array in ascending order. For primitive arrays, it sorts the actual array.

```
int[] arr = {5, 2, 8, 1, 3};

Arrays.sort(arr);

// Output: [1, 2, 3, 5, 8]
```

Descending order for wrapper arrays:

```
Integer[] arr = {5, 2, 8, 1, 3};

Arrays.sort(arr, Collections.reverseOrder());

// Output: [8, 5, 3, 2, 1]
```

Note: `Collections.reverseOrder()` cannot be used directly with primitive arrays like `int[]`.

## **2.&#x20;**`Arrays.binarySearch()`

Searches for an element in a sorted array using binary search. Returns its index if found, otherwise returns a negative value.

```
int[] arr = {10, 20, 30, 40, 50};

int index = Arrays.binarySearch(arr, 30);

// Output: 2
```

## **3.&#x20;**`Arrays.toString()`

Converts an array into a readable string representation. Very useful for printing arrays.

```
int[] arr = {10, 20, 30};

System.out.println(Arrays.toString(arr));

// Output: [10, 20, 30]
```

## **4.&#x20;**`Arrays.equals()`

Checks whether two arrays contain the same elements in the same order.

```
int[] a = {1, 2, 3};
int[] b = {1, 2, 3};

System.out.println(Arrays.equals(a, b));

// Output: true
```

## **5.&#x20;**`Arrays.fill()`

Fills every element of an array with a specified value.

```
int[] arr = new int[5];

Arrays.fill(arr, 10);

// Output: [10, 10, 10, 10, 10]
```

Fill a specific range (`fromIndex` inclusive, `toIndex` exclusive):

```
int[] arr = {1, 2, 3, 4, 5};

Arrays.fill(arr, 1, 4, 99);

// Output: [1, 99, 99, 99, 5]
```

## **6.&#x20;**`Arrays.copyOf()`

Creates a new array by copying the original array. You can also specify the new length.

```
int[] arr = {1, 2, 3};

int[] copy = Arrays.copyOf(arr, arr.length);

// Output: [1, 2, 3]
```

Increase the size:

```
int[] copy = Arrays.copyOf(arr, 5);

// Output: [1, 2, 3, 0, 0]
```

## **7.&#x20;**`Arrays.copyOfRange()`

Copies a specific range of an array into a new array. The ending index is exclusive.

```
int[] arr = {10, 20, 30, 40, 50};

int[] copy = Arrays.copyOfRange(arr, 1, 4);

// Output: [20, 30, 40]
```

## **8.&#x20;**`array.length`

Returns the number of elements in an array. Important: `length` is a property, not a method.

```
int[] arr = {10, 20, 30};

System.out.println(arr.length);

// Output: 3
```

## **9.&#x20;**`System.arraycopy()`

Copies elements from one array into another. Useful when you want more control over copying.

```
int[] source = {1, 2, 3, 4, 5};
int[] destination = new int[5];

System.arraycopy(source, 0, destination, 0, 5);

// Output: [1, 2, 3, 4, 5]
```

Syntax:

```
System.arraycopy(source, sourcePos,
                 destination, destinationPos,
                 length);
```

## **10.&#x20;**`array.clone()`

Creates a shallow copy of an array.

```
int[] arr = {1, 2, 3};

int[] copy = arr.clone();

// Output: [1, 2, 3]
```

For primitive arrays, changing the copy does not change the original.

# **2. IMPORTANT – Frequently Useful in Placements**

## **11.&#x20;**`Arrays.deepToString()`

Prints multidimensional arrays in a readable format.

```
int[][] arr = {
    {1, 2},
    {3, 4}
};

System.out.println(Arrays.deepToString(arr));

// Output: [[1, 2], [3, 4]]
```

## **12.&#x20;**`Arrays.deepEquals()`

Compares multidimensional arrays based on their contents.

```
int[][] a = {{1, 2}, {3, 4}};
int[][] b = {{1, 2}, {3, 4}};

System.out.println(Arrays.deepEquals(a, b));

// Output: true
```

## **13.&#x20;**`Arrays.asList()`

Converts an array of objects into a fixed-size List backed by the array.

```
String[] arr = {"Java", "Python", "C++"};

List<String> list = Arrays.asList(arr);

System.out.println(list);

// Output: [Java, Python, C++]
```

Important:

- You can use `set()` to replace elements.
- You cannot add or remove elements.
- For `int[]`, `Arrays.asList(arr)` creates a list containing the entire primitive array as one element, not a list of integers.

For a resizable list:

```
List<Integer> list = new ArrayList<>(
    Arrays.asList(1, 2, 3)
);

list.add(4);
```

## **14.&#x20;**`Arrays.stream()`

Converts an array into a Stream, allowing operations like sum, average, maximum, minimum, filtering, etc.

```
int[] arr = {10, 20, 30, 40};

int sum = Arrays.stream(arr).sum();

// Output: 100
```

Other useful operations:

```
int max = Arrays.stream(arr).max().getAsInt();

int min = Arrays.stream(arr).min().getAsInt();

double avg = Arrays.stream(arr).average().getAsDouble();

long count = Arrays.stream(arr).count();
```

## **15.&#x20;**`Arrays.parallelSort()`

Sorts an array using parallel processing. Can be useful for large arrays.

```
int[] arr = {5, 2, 8, 1, 3};

Arrays.parallelSort(arr);

// Output: [1, 2, 3, 5, 8]
```

## **16.&#x20;**`Arrays.hashCode()`

Returns a hash code based on the contents of an array. Useful when working with hash-based structures.

```
int[] arr = {1, 2, 3};

int hash = Arrays.hashCode(arr);
```

## **17.&#x20;**`Arrays.deepHashCode()`

Returns a hash code based on the contents of a multidimensional array.

```
int[][] arr = {{1, 2}, {3, 4}};

int hash = Arrays.deepHashCode(arr);
```

## **18.&#x20;**`Arrays.setAll()`

Sets every array element using a generated value based on its index.

```
int[] arr = new int[5];

Arrays.setAll(arr, i -> i * 2);

// Output: [0, 2, 4, 6, 8]
```

## **19.&#x20;**`Arrays.parallelSetAll()`

Similar to `setAll()`, but computes elements in parallel.

```
int[] arr = new int[5];

Arrays.parallelSetAll(arr, i -> i * 2);

// Output: [0, 2, 4, 6, 8]
```

## **20.&#x20;**`Arrays.compare()`

Lexicographically compares two arrays. Returns a negative number, zero, or a positive number.

```
int[] a = {1, 2, 3};
int[] b = {1, 2, 4};

int result = Arrays.compare(a, b);

// Output: negative value
```

## **21.&#x20;**`Arrays.mismatch()`

Returns the index of the first position where two arrays differ. Returns `-1` if they are identical.

```
int[] a = {1, 2, 3, 4};
int[] b = {1, 2, 9, 4};

int index = Arrays.mismatch(a, b);

// Output: 2
```

# **3. GOOD TO KNOW – Advanced / Less Frequently Used**

These are useful when solving advanced DSA problems or working with Java's Stream API.

## **22.&#x20;**`Arrays.spliterator()`

Creates a Spliterator for an array, which can be used to traverse or split elements for parallel processing.

```
int[] arr = {10, 20, 30};

Spliterator.OfInt sp = Arrays.spliterator(arr);

sp.forEachRemaining((int x) -> System.out.println(x));
```

## **23.&#x20;**`Arrays.stream(arr, start, end)`

Creates a stream from a specific portion of an array. The ending index is exclusive.

```
int[] arr = {10, 20, 30, 40, 50};

int sum = Arrays.stream(arr, 1, 4).sum();

// Output: 90
```

## **24.&#x20;**`Arrays.parallelPrefix()`

Performs a cumulative operation on array elements. For example, calculates prefix sums.

```
int[] arr = {1, 2, 3, 4, 5};

Arrays.parallelPrefix(arr, (a, b) -> a + b);

// Output: [1, 3, 6, 10, 15]
```

## **25.&#x20;**`Arrays.copyOfRange()`**&#x20;with a larger end index**

You can also copy an array into a larger range. Remaining elements receive default values.

```
int[] arr = {1, 2, 3};

int[] copy = Arrays.copyOfRange(arr, 0, 5);

// Output: [1, 2, 3, 0, 0]
```

## **26.&#x20;**`Arrays.compareUnsigned()`

Compares primitive arrays as unsigned values instead of signed values. Useful for low-level programming.

```
byte[] a = {1, 2};
byte[] b = {1, 3};

int result = Arrays.compareUnsigned(a, b);

// Output: negative value
```

## **27.&#x20;**`Arrays.mismatch()`**&#x20;with a specific range**

Checks the first mismatch between specified ranges of two arrays.

```
int[] a = {1, 2, 3, 4, 5};
int[] b = {9, 2, 3, 8, 5};

int index = Arrays.mismatch(a, 1, 4, b, 1, 4);

// Output: 3 (absolute index in the original arrays)
```

# **4. Array Properties & Basic Operations – Must Know for DSA**

These aren't methods from `Arrays`, but you'll use them constantly.

## **28. Declare an array**

```
int[] arr = new int[5];

int[] nums = {1, 2, 3, 4, 5};
```

## **29. Access an element**

```
int[] arr = {10, 20, 30};

System.out.println(arr[0]); // 10
```

## **30. Update an element**

```
int[] arr = {10, 20, 30};

arr[1] = 99;

// [10, 99, 30]
```

## **31. Traverse using a normal for loop**

```
int[] arr = {10, 20, 30};

for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}
```

## **32. Traverse using enhanced for loop**

```
int[] arr = {10, 20, 30};

for (int num : arr) {
    System.out.println(num);
}
```

## **33. Find the sum manually**

```
int sum = 0;

for (int num : arr) {
    sum += num;
}
```

## **34. Find maximum and minimum manually**

```
int max = arr[0];
int min = arr[0];

for (int num : arr) {
    max = Math.max(max, num);
    min = Math.min(min, num);
}
```

## **35. Reverse an array manually**

```
int left = 0;
int right = arr.length - 1;

while (left < right) {
    int temp = arr[left];
    arr[left] = arr[right];
    arr[right] = temp;

    left++;
    right--;
}
```

Java doesn't provide a direct `reverse()` method for primitive arrays.

## **36. Convert an array to a List**

For an `Integer[]`:

```
Integer[] arr = {1, 2, 3};

List<Integer> list = new ArrayList<>(Arrays.asList(arr));
```

## **37. Convert a List to an array**

```
List<Integer> list = Arrays.asList(1, 2, 3);

Integer[] arr = list.toArray(new Integer[0]);
```

For primitive `int[]`, you can use a stream:

```
int[] arr = list.stream()
                .mapToInt(Integer::intValue)
                .toArray();
```

## **38. Check whether an array contains an element**

There is no direct `contains()` method for primitive arrays.

For an `Integer[]`:

```
Integer[] arr = {10, 20, 30};

boolean found = Arrays.asList(arr).contains(20);

// true
```

For `int[]`:

```
int[] arr = {10, 20, 30};

boolean found = Arrays.stream(arr).anyMatch(x -> x == 20);
```

## **39. Get the index of an element**

There is no direct `indexOf()` method for arrays.

```
int[] arr = {10, 20, 30};

int index = -1;

for (int i = 0; i < arr.length; i++) {
    if (arr[i] == 20) {
        index = i;
        break;
    }
}

// Output: 1
```

## **40. Swap two array elements**

Java doesn't have a built-in array swap method.

```
int temp = arr[i];

arr[i] = arr[j];

arr[j] = temp;
```

## **41. Create a 2D array**

```
int[][] arr = new int[3][4];
```

This creates 3 rows and 4 columns.

Initialize directly:

```
int[][] arr = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};
```

## **42. Get the number of rows and columns**

```
int rows = arr.length;

int cols = arr[0].length;
```

For a potentially empty or jagged array, check row availability before accessing it.

## **43. Traverse a 2D array**

```
for (int i = 0; i < arr.length; i++) {

    for (int j = 0; j < arr[i].length; j++) {

        System.out.print(arr[i][j] + " ");
    }

    System.out.println();
}
```

## **44. Copy a 2D array**

`clone()` on a 2D array only copies the outer array. To copy each row independently:

```
int[][] copy = new int[arr.length][];

for (int i = 0; i < arr.length; i++) {
    copy[i] = arr[i].clone();
}
```

# **5. Important Java&#x20;**`Math`**&#x20;Functions Used Alongside Arrays**

These aren't array methods, but you'll frequently use them in array-based DSA problems.

| Function         | Explanation                                           | Example                   |
| ---------------- | ----------------------------------------------------- | ------------------------- |
| `Math.max(a, b)` | Returns the larger value.                             | `Math.max(10, 20)` → `20` |
| `Math.min(a, b)` | Returns the smaller value.                            | `Math.min(10, 20)` → `10` |
| `Math.abs(a)`    | Returns absolute value.                               | `Math.abs(-10)` → `10`    |
| `Math.sqrt(a)`   | Returns square root.                                  | `Math.sqrt(25)` → `5.0`   |
| `Math.pow(a, b)` | Calculates a raised to power b.                       | `Math.pow(2, 3)` → `8.0`  |
| `Math.ceil(a)`   | Rounds up to the next integer-valued double.          | `Math.ceil(4.2)` → `5.0`  |
| `Math.floor(a)`  | Rounds down.                                          | `Math.floor(4.8)` → `4.0` |
| `Math.round(a)`  | Rounds to nearest integer (for double, returns long). | `Math.round(4.6)` → `5`   |
| `Math.log(a)`    | Natural logarithm.                                    | `Math.log(10)`            |
| `Math.random()`  | Generates a random double between 0.0 and 1.0.        | `Math.random()`           |

# **6. Quick Revision – Most Important Methods**

These are the ones I'd recommend memorizing first for placements.

| Method / Property       | Purpose                      |
| ----------------------- | ---------------------------- |
| `Arrays.sort()`         | Sort array                   |
| `Arrays.binarySearch()` | Binary search                |
| `Arrays.toString()`     | Print array                  |
| `Arrays.equals()`       | Compare arrays               |
| `Arrays.fill()`         | Fill array                   |
| `Arrays.copyOf()`       | Copy array                   |
| `Arrays.copyOfRange()`  | Copy a range                 |
| `Arrays.deepToString()` | Print 2D array               |
| `Arrays.deepEquals()`   | Compare 2D arrays            |
| `Arrays.asList()`       | Convert object array to List |
| `Arrays.stream()`       | Perform stream operations    |
| `Arrays.parallelSort()` | Parallel sorting             |
| `System.arraycopy()`    | Copy array elements          |
| `arr.clone()`           | Clone array                  |
| `arr.length`            | Get array size               |
| `Math.max()`            | Maximum                      |
| `Math.min()`            | Minimum                      |
| `Math.abs()`            | Absolute value               |

## **7. Important things to remember**

**1. Array vs ArrayList**

| Array                | ArrayList         |
| -------------------- | ----------------- |
| Fixed size           | Dynamic size      |
| `arr.length`         | `list.size()`     |
| `arr[i]`             | `list.get(i)`     |
| `arr[i] = 10`        | `list.set(i, 10)` |
| No direct `add()`    | `list.add()`      |
| No direct `remove()` | `list.remove()`   |

**2. Java version compatibility**

Some methods require newer Java versions:

| Method                  | Introduced |
| ----------------------- | ---------- |
| `Arrays.sort()`         | Java 1.2   |
| `Arrays.binarySearch()` | Java 1.2   |
| `Arrays.asList()`       | Java 1.2   |
| `Arrays.stream()`       | Java 8     |
| `Arrays.setAll()`       | Java 8     |
| `Arrays.parallelSort()` | Java 8     |
| `Arrays.compare()`      | Java 9     |
| `Arrays.mismatch()`     | Java 9     |

**3. Three common mistakes**

- `arr.length` is a property, not `arr.length()`.
- `list.size()` is a method, not `list.length`.
- `Arrays.equals()` compares 1D array contents; use `Arrays.deepEquals()` for nested arrays.

**My recommendation for your placement preparation:** Master sections 1, 2 and 4 first. You don't need to memorize every advanced utility method. Focus on knowing what exists, when to use it, and its time complexity where relevant.