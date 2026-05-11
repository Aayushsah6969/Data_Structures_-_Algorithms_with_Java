public class IncreasingOrder {
    public static void printer(int n, int i) {

        if(i<=n){
            System.out.println(i);
            printer(n,i+1);
        }
    }
    public static void main(String[] args) {
        printer(5,1);
    }
}
