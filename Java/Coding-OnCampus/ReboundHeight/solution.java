import java.util.*;
class Solution {

    public double reboundHeight(double H, double P, int N) {

        // YOUR CODE HERE
         double ans = H * (Math.pow((P/100),N));

        return ans;
    }
}