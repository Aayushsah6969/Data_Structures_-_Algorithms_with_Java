import java.util.*;
public class reverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        // System.out.println(num%10);
        int rev =0;
        while(num != 0){
            rev = (rev*10)+(num % 10);
            num = num/10;
        }
        System.out.print("Reverse of a number is: "+rev);
        sc.close();
    }
}
