import java.util.*;

public class LinearSearch {

    public static int search(int[] arr, int key) {
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == key) {
                return i;  // found
            }
        }
        return -1;  // not found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] values = {2, 4, 6, 7, 12, 43, 5, 7, 33, 9};

        System.out.print("Enter the key to search: ");
        int key = sc.nextInt();

        int index = search(values, key);

        if(index != -1) {
            System.out.println("Key found at position: " + index);
        } else {
            System.out.println("Key not found");
        }
    }
}