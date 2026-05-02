public class DiagonalSum {

    public static int primarayDig(int matrix[][]){
        int sum = 0;
        for(int i = 0; i < matrix.length; i++){
            sum += matrix[i][i];
        }
        return sum;
    }

    public static int secondaryDig(int matrix[][]){
        int sum = 0;
        int n = matrix.length;
        for(int i = 0; i < n; i++){
            sum += matrix[i][n - i - 1];
        }
        return sum;
    }

    public static void main(String[] args) {
        int matrix[][]={
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10,11,12},
            {13,14,15,16}
        }; 

        int sum1 = primarayDig(matrix);
        int sum2 = secondaryDig(matrix);
        int sum = sum1 + sum2;

        System.out.println("Primary Diagonal Sum = " + sum1);
        System.out.println("Secondary Diagonal Sum = " + sum2);
        System.out.println("Total Sum = " + sum);
    }
}