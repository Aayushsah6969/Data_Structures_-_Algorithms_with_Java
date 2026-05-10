public class PrivateExample{
    public static void main(String[] args) {
        Box b = new Box();
        b.setHeight(5);
        System.out.println(b.getHeight());
        b.setLength(8);
        System.out.println(b.getLength());
    }
}

class Box{
       private int height;
       private int length;

       int getHeight(){
        return this.height;
       }
       int getLength(){
        return this.length;
       }

        void setHeight(int height){
            this.height = height;
        }
        void setLength(int length){
            this.length = length;
        }
}


