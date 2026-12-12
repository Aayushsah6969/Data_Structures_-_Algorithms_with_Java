public class binarySearch {
    public static int search(int arr[], int x){
        int low=0, high=arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid] == x) {
                return mid;
            }

            if(arr[mid]<x){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return -1;

    }

    public static void main(String args[]){
        int arr[]={2,3,4,10,50};
        int x =10;
        int result = search(arr,x);
        if(result == -1){
            System.out.println("Not Present");
        }else{
            System.out.println("Present");
        }
    }
}
