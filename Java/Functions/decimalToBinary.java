import java.util.*;
public class decimalToBinary {
    public static int calc(int n){
        int value=0, rem=0, p=0, bin=0;
        // while(n != 0){
        //     rem = rem*10 + (n%2);
        //     // rem = rem*10;
        //     n=n/2;
        // }
        // return rem;
        while(n>0){
            rem = n%2;
            bin = (int) (bin + rem * Math.pow(10,p));
            p++;
            n = n/2;
        }
        return bin;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the decimal number: ");
        int num = sc.nextInt();
        int bin = calc(num);
        System.out.println("The binary of "+num+" is "+bin);
        sc.close();
    }
}
