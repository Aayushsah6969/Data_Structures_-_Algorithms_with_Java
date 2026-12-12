import java.util.*;
public class CircleArea {
    public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the radius: ");
      float rad = sc.nextFloat();
      float area = 3.14f * rad * rad;
        sc.close();
      System.out.println("Area of your circle is: "+ area);
      }
}
