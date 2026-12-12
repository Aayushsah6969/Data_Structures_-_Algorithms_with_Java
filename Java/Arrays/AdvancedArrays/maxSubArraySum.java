
public class maxSubArraySum {
    public static void main(String[] args) {
        int currSum=0, maxSum=0;
    int arr[]={1,-2,6,-1,-3,5,8,-3};
    int size = arr.length-1;
    for(int i=0;i<=size;i++){
        int start =i;
        for(int j=i; j<=size;j++){
            int end=j;
            for(int k=start; k<=end; k++){
                currSum +=arr[k];
                System.out.println(currSum);
                if(currSum>maxSum){
                    maxSum=currSum;
                } 
            }
        }
    }
    System.out.println("max sum = "+maxSum);
    }
}
