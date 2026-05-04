public class KadanesAlgo {
    public static void main(String[] args) {
        int arr[]={-1};
        int size=arr.length-1;
        int currSum=0, maxSum=0;
        for(int i=0; i<=size; i++){
            currSum += arr[i];
            if(currSum < 0){
                currSum = 0;
            }
            System.out.println("Current Sum ="+currSum);
            if(currSum > maxSum){
                maxSum=currSum;
            }
        }
        System.out.println("THE MAX SUM ="+maxSum);
    }
}
