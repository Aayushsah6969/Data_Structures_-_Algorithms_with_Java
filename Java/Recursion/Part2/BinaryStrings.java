public class BinaryStrings {

    public static void printBinary(int n, int lastPlace, String str){

        if(n == 0){
            System.out.println(str);
            return;
        }

        // place 0
        printBinary(n - 1, 0, str + "0");

        // place 1 only if previous was 0
        if(lastPlace == 0){
            printBinary(n - 1, 1, str + "1");
        }
    }

    public static void main(String[] args) {
        printBinary(3, 0, "");
    }
}