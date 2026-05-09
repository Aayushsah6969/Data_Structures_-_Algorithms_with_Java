public class getIthBit {
    public static int getIthBitVal(int n, int i){
        int bitMask = 1<<i;
        if((n & bitMask)==0){
            return 0;
        }else{
            return 1;
        }
    }

    public static int setIthBitVal(int n, int i){
        int bitMask = 1<<i;
        if((n | bitMask)==0){
            return 0;
        }else{
            return 1;
        }
    }

    public static int clearIthBitVal(int n, int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
    public static void main(String[] args) {
        int n = 9;
        int bit = 3;
        // int bitValue = (n & (1<<bit));
        System.out.println(getIthBitVal(n, bit));
        System.out.println(setIthBitVal(n, bit));
        System.out.println(clearIthBitVal(10, 1));

    }
}
