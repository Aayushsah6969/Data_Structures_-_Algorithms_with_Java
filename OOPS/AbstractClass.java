public class AbstractClass {
    public static void main(String[] args) {
        Horse h = new Horse();
        h.eat();
        h.move();
        Chicken c = new Chicken();
        c.eat();
        c.move();
    }
}

abstract class Animal{
    void eat(){
        System.out.println("All animals eat");
    }

    abstract void move();
}

class Horse extends Animal{
    void move(){
        System.out.println("Horses run");
    }
}

class Chicken extends Animal{
    void move(){
        System.out.println("Chicken flies");
    }
}