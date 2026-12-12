import java.util.*;
public class passInFunc {
    public static void update(int arr[], int n){
        for(int i=0; i<n; i++){
            arr[i]=arr[i]*2;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = sc.nextInt();
        int values[] = new int[size];
        System.out.print("Enter values in the array: ");
        for(int i=0; i<size; i++){
            values[i]=sc.nextInt();
        }
        update(values, size);
        System.out.println("Your updated values: ");
        for(int i=0; i<size; i++){
            System.out.print(values[i]+" ");
        }
    }
}
