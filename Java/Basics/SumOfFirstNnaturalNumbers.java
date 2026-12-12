import java.util.*;
public class SumOfFirstNnaturalNumbers {
    public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.print("Enter nth term: ");
int n = sc.nextInt();
int org=n;
int sum=0;
while(n >=1){
    sum = sum + n;
    n--;
}
System.out.println("Sum till {"+ org+ " th term} is = "+sum);
    } 
}
