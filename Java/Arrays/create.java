import java.util.*;

public class create {
    public static void main(String args[]) {
        int marks[] = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 numbers in aaray: ");
        for (int i = 0; i < 5; i++) {
            marks[i] = sc.nextInt();
        }
        marks[2]=marks[2]*2;
        System.out.println("Your array is: ");
        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + " ");
        }
    }
}