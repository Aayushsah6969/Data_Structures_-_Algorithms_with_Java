public class ArmstrongNumber {
public static void main(String[] args){
    int n = 153;
    int temp = n;
    int sum = 0;
    while(temp > 0){
        // temp = temp/10;
        sum += Math.pow(temp%10,3);
        temp = temp/10;

    }
    if(sum == n){
        System.out.println(n + " is an Armstrong number.");
    } else {
        System.out.println(n + " is not an Armstrong number.");
    }
}
}
