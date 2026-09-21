import java.util.HashSet;

class SecondLargest{
    public static void main(String[] args){
        HashSet<Integer> set = new HashSet<>();
        int arr[] = {12, 35, 34, 1, 10, 34, 1};
        for(int i : arr){
            set.add(i);
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int i : set){
            if(i > largest){
                secondLargest = largest;
                largest = i;
            } else if(i > secondLargest && i != largest){
                secondLargest = i;
            }
        }
        System.out.println("Second largest: " + secondLargest);
    }
}