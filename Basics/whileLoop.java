import java.util.*;
public class whileLoop {
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter nth term: ");
    int n = sc.nextInt();
    int i=0;
    while(n>=i){
        System.out.print(i+" ");
        i++;
    }
    System.out.println("\n");
}}
