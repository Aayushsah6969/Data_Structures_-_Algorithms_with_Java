
public class PrintSubarray {
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        int size = arr.length-1;
        for(int i=0;i<=size;i++){
            int start=i;
            for(int j=i; j<=size; j++){
                int end = j;
                for(int k=start;k<=end;k++){
                    System.out.print(arr[k]+" ");
                }
                    System.out.println();

            }
                    System.out.println();

        }
    }
}
