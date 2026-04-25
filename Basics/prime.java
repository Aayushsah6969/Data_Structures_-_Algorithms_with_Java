import java.util.*;
public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number to check: ");
        int num = sc.nextInt();
        if(num <= 1){
            System.out.println("Not a prime number.");
        }else{
             boolean isPrime = true;
            for( int i = 2; i <= Math.sqrt(num); i++){
                if(num % i == 0){
                   isPrime = false;
                    break;
                }
            }
             if (isPrime) {
                System.out.println("PRIME");
            } else {
                System.out.println("Not Prime");
            }
        }
        sc.close();
    }
}
