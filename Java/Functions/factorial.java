import java.util.*;
public class factorial {
    public static int factFunc(int num) {
        int fact=1;
        while(num != 0){
            fact = fact * num;
            num=num-1;
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int value = factFunc(n);
        System.out.println("Factoril is = "+value);
        sc.close();
    }
}
