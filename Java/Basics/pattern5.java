/*
A
BC
DEF
GHIJ
*/
public class pattern5 {
    public static void main(String[] args) {
        char ch = 'A';
        // ch++;
        // System.out.println(ch);
        int i,j;
        for(i=1; i<=4; i++){
            for(j=1; j<=i; j++){
                System.out.print(ch++);
            }
            System.out.print("\n");
        }
        
    }
}
