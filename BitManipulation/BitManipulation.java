
public class BitManipulation {
    public static void main(String[] args) {
        int n =5;
        int pos = 3;
        int bitMask = n << pos;
        System.out.println("BitMask = "+bitMask);
        if((bitMask & n) == 0){
            System.out.println("Bit was zero");
        }else{
            System.out.println("Bit was one");
        }
    }
}
