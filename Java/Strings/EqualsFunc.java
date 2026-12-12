
public class EqualsFunc {
    public static void main(String[] args) {
        String s1 = "Aayush";
        String s2 = "Aayush";
        String s3 = new String("Aayush");

        if(s1 == s2){
            System.out.println("S1 & s2 equal");
        }else{
            System.out.println("S1 & s2 NOT equal");
        }
        if(s1 == s3){
            System.out.println("S1 & s3 equal");
        }else{
            System.out.println("S1 & s3 NOT equal");
        }
        if(s1.equals(s3)){
            System.out.println("S1 & s3 equal");
        }else{
            System.out.println("S1 & s3 NOT equal");
        
        }
    }
}
