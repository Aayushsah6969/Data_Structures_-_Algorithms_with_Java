public class MethodOverloading {
    public static void main(String[] args) {
        Calculate c = new Calculate();
        System.out.println(c.sum(3,4));
        System.out.println(c.sum(4.5,5.5));
        System.out.println(c.sum(2.3f,3.3f));
    }
}

class Calculate{
    int sum(int a, int b){
        return a+b;
    }
    float sum(float a, float b){
        return a+b;
    }
    double sum(double a, double b){
        return a+b;
    }
}
