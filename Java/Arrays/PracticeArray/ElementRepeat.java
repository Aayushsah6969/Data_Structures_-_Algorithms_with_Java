/*
Question 1:
Given an integer array nums, return true if any value appears at 
least twice in the array, and return false if every element is distinct.
Example 1:Input:nums = [1, 2, 3, 1] Output:   true 
*/

public class ElementRepeat {
    public static void main(String[] args) {
        int num[]={1,2,1,1};
        boolean found=false;
        for(int i=0; i<num.length;i++){
            for(int j=i+1; j<num.length;j++){
                if(num[i]==num[j]){
                    // return true;
                    // System.out.println("True");
                    found = true;
                    break;
                }
            }
            if(found) break;
        }
        System.out.println(found);
    }
}
