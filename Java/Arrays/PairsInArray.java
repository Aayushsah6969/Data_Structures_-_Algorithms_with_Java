
public class PairsInArray {
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        int size = arr.length-1;
        for(int i=0; i<=size;i++){
            for(int j=0;j<=size;j++){
                System.out.println("("+arr[i]+","+arr[j]+")");
            }
        }
    }
}
