public class ConstructorChaining {
    public static void main(String[] args) {

        Dog d = new Dog();
    }
}
class Animal {

    Animal() {
        System.out.println("Animal Constructor");
    }
}

class Dog extends Animal {

    Dog() {
        super(); // calls parent constructor
        System.out.println("Dog Constructor");
    }
}

