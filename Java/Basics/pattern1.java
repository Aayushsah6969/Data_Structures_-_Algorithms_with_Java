/*
*
**
***
****
*****
Now another
******
*****
****
***
**
*/

public class pattern1 {
    public static void main(String[] args) {
        int i,j;
        for( i=0;i<5;i++){
            for(j=0; j<=i; j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }
System.out.println("Now another");
        for(i=5; i>0; i--){
            for(j=0; j<=i; j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }
    }
}
