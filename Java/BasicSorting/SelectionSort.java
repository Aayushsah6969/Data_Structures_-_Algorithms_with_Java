
public class SelectionSort {
    public static void main(String[] args) {
        int arr[]={5,4,1,3,2};
        int size = arr.length-1;
        for(int i=0;i<=size;i++){
            int minPos=i;
            for(int j=i+1;j<=size;j++){
                if(arr[minPos]>arr[j]){
                    minPos=j;
                }
            }
            int temp = arr[minPos];
            arr[minPos]=arr[i];
            arr[i]=temp;
        }
        for(int i=0;i<arr.length;i++){
            System.err.println(arr[i]);
        }
    }
}
