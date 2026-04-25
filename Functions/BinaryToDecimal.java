import java.util.*;
public class BinaryToDecimal {
    public static void Convert(int bin) {
        int dec =0;
        dec = (bin % 10);
        bin=bin/10;
        int len = String.valueOf(bin).length();
        System.out.println(len);
        for(int i=1; i<=len; i++){
            int ld = bin%10;
            dec = (int)(dec + ld*(Math.pow(2, i)));
            bin/=10;
        }
        System.out.println("The decimal = "+dec);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary: ");
        int num = sc.nextInt();
        Convert(num);
        sc.close();
    }
}
