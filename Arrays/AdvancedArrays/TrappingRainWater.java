public class TrappingRainWater {
    public static int maximum(int a, int b) {
        int max = (a > b) ? a : b;
        return max;
    }

    public static int minimum(int a, int b) {
        int min = (a < b) ? a : b;
        return min;
    }

    public static int[] leftMaxCalc(int height[], int size) {
        int leftMax[] = new int[size];
        leftMax[0] = height[0];
        for (int i = 1; i <= (size - 1); i++) {
            leftMax[i] = maximum(height[i], leftMax[i - 1]);
        }
        return leftMax;
    }

    public static int[] rightMaxCalc(int height[], int size) {
        int rightMax[] = new int[size];
        rightMax[size - 1] = height[size - 1];
        for (int i = size - 2; i >= 0; i--) {
            rightMax[i] = maximum(height[i], rightMax[i + 1]);
        }
        return rightMax;
    }

    public static void calcWater(int leftMaxArr[], int rightMaxArr[], int height[], int width, int size) {
        int TotalWater = 0;
        for (int i = 0; i < size; i++) {

            int wl = minimum(leftMaxArr[i], rightMaxArr[i]);
            int water = (wl - height[i]) * width;
            System.out.println("Water = " + water);

            TotalWater += water;
        }
            System.out.println("Total water Trapped =" + TotalWater);

    }

    public static void main(String[] args) {
        int height[] = { 4, 2, 0, 6, 3, 2, 5 };
        int width = 1;
        int size = height.length;

        int leftMaxArr[] = new int[size];
        leftMaxArr = leftMaxCalc(height, size);

        System.out.println("Left Max Boundaries: ");
        for (int i = 0; i < size; i++) {
            System.out.print(leftMaxArr[i] + " ");
        }
        System.out.println();

        int rightMaxArr[] = new int[size];
        rightMaxArr = rightMaxCalc(height, size);

        System.out.println("Right Max Boundaries: ");
        for (int i = 0; i < size; i++) {
            System.out.print(rightMaxArr[i] + " ");
        }
        System.out.println();

        calcWater(leftMaxArr, rightMaxArr, height, width, size);
    }
}
