public class ReverseArray {
    public static void swap(int i, int j, int arr[]){
        int temp = arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10,12,14};
        int size = arr.length;
        System.out.println("Size of array "+size);
        int f=0, l=size-1;
        while(f<=l){
            swap(f,l,arr);
            f++;
            l--;
        }
            System.out.println("Reversed array: ");

        for(int k=0; k<size;k++){
            System.out.print(" "+arr[k]);
            
        }
    }
}
