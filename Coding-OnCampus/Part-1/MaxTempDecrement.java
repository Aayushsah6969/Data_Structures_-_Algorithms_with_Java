public class MaxTempDecrement {
    public static void main(String[] args){
        int arr[]={30, 25, 15, 22, 18};
        int i, diff=0, maxdiff=0;
        for(i=0; i<arr.length-1; i++){
            diff = arr[i] - arr[i+1];
            if(diff > maxdiff){
                maxdiff = diff;
            }
        }
        System.out.println(maxdiff);
    }
}
