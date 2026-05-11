public class SuperKeyword {
    public static void main(String[] args) {
        Phone p = new Phone();
    }
}

class Laptop{
    Laptop(){
        System.out.println("This is a laptop");
    }
}

class Phone extends Laptop{
    Phone(){
        System.out.println("This is a phone");
    }
}
