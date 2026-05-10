public class MethodOverriding {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.eat();
        Deer d = new Deer();
        d.eat();
    }
}

class Animal{
    void eat(){
        System.out.println("Eats Anything");
    }
}

class Deer extends Animal{
    void eat(){
        System.out.println("Eats Grass Only");
    }
}