public class Interface1 {
    public static void main(String[] args) {
        Bird a = new Bird();
        a.lives();
        Horse h = new Horse();
        h.lives();
    }
}

interface Animal{
    void lives();
}

class Bird implements Animal{
    public void lives(){
        System.out.println("Flies");
    }
}

class Horse implements Animal{
    public void lives(){
        System.out.println("Runs");
    }
}