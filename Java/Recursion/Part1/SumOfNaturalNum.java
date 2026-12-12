public class SumOfNaturalNum {
    public static int printer(int n){
        // int i=1;
        if(n == 1){
            return 1;
        }
        int n1 = printer(n-1);
        int n2 = n + n1;
        return n2;
    }
    public static void main(String[] args) {
        // int sum = ;
        System.out.println("Sum = "+printer(5));
    }
}
