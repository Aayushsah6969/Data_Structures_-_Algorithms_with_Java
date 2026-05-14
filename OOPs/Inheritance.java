
public class Inheritance {
    public static void main(String[] args) {
        Fish f = new Fish();
        f.eat();
        f.swim();
    }
}

class Animal{
    void eat(){
System.out.println("Eats");
    }
    void breathe(){
System.out.println("Breahtes");
    }
}

class Fish extends Animal{
    void swim(){
System.out.println("Swims");
    }
}
