import java.util.*;
public class function1 {
    public static int sumFunc(int a, int b) {
     int sum = a+b;
     return sum;   
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers a & b: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int value = sumFunc(a,b);
        System.out.println("This is the sum = "+value);
        sc.close();
    }
}
