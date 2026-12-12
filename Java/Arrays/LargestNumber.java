
public class LargestNumber {
    public static void main(String[] args) {
        int arr[]={12,23,34,45,43,4,53,34,46,23,1,5,2,6,7,4,5,3,48,9};
        int high=arr[0];
        int i;
        for(i=0;i<arr.length;i++){
            if(arr[i]>high){
                high=arr[i];
            }
        }
        System.out.println("Highest numberin arrray: "+high);
    }
}
