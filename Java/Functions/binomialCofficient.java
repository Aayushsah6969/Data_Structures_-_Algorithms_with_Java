import java.util.*;

public class binomialCofficient {

    public static int calcFactorial(int num){
        int fact = 1;
        for(int i = 1; i <= num; i++){
            fact = fact * i;
        }
        return fact;
    }

    public static void calcBinominal(int nFact, int rFact, int nrFact){
        float value = (float) nFact / (rFact * nrFact);
        System.out.println("Binomial coefficient is = " + value);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        System.out.print("Enter value of r: ");
        int r = sc.nextInt();

        // ✅ validation
        if (r > n || n < 0 || r < 0) {
            System.out.println("Invalid input! Ensure n >= r and both >= 0");
            return;
        }

        int nFact = calcFactorial(n);
        int rFact = calcFactorial(r);
        int nrFact = calcFactorial(n - r);

        calcBinominal(nFact, rFact, nrFact);
    }
}