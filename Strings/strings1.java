import java.util.*;
public class strings1{
    public static void PrintLetters(String str){
        for(int i=0; i<str.length();i++){
        System.out.println("The String = "+str.charAt(i));
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a string: ");
        // String str = sc.nextLine();
        String str = "Aayush";
        System.out.println("The String = "+str);
        System.out.println("Length of String = "+str.length());

        //String Concatenation
        String str1 = "Kumar";
        String res = str + " " + str1;
        System.out.println("Concatenation of String = "+res);

        //Charater at any particular index
        System.out.println("The Character at 2 in String = "+res.charAt(2));

        //Printing each characters:
        PrintLetters(str1);
        sc.close();
    }
}