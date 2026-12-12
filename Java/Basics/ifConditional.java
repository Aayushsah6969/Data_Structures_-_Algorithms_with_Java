import java.util.*;
public class ifConditional {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        if(age>=18 && age<=70){
            System.out.println("You can vote for upper house");
        }else if(age>=10 && age<18){
System.out.println("You can vote for lower house");
        }else{
            System.out.println("You cant vote");
        }
        sc.close();

    }
}
