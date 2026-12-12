public class Example{
    public static void main(String[] args) {
        Box b = new Box();
        b.setHeight(5);
        System.out.println(b.height);
        b.setLength(8);
        System.out.println(b.length);
    }
}

class Box{
        int height;
        int length;

        void setHeight(int newHt){
            height = newHt;
        }
        void setLength(int newLen){
            length = newLen;
        }
}


