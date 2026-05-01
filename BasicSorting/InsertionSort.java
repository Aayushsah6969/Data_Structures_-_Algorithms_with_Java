public class InsertionSort {
    public static void main(String[] args) {
        int arr[] = {4, 3, 2, 5};

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];   // element to insert
            int j = i - 1;

            // shift elements greater than key
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            // insert key at correct position
            arr[j + 1] = key;
        }

        // print sorted array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}