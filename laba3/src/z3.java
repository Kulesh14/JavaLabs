import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class z3 {
    public static void main(String[] args) {
        try {
            int[][] matr = readMatrix(args[0]);
            double[] ans = solveSystem(matr);
            for (int i = 0; i < ans.length; i++){
                System.out.printf("x%d = %.2f%n", i + 1, ans[i]);
            }
        } catch (InputMismatchException e) {
            System.err.println("Введены не числа");
        } catch (IllegalStateException e) {
            System.err.println("Сканер зкакрыт");
        } catch (NoSuchElementException e) {
            System.err.println("Чисел слишком мало");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public static int[][] readMatrix(String fileName) throws IllegalStateException, NoSuchElementException, InputMismatchException, FileNotFoundException, TooMuchException {
        Scanner scan = new Scanner(new File(fileName));
        int n = scan.nextInt();
        int[][] arr = new int[n][n + 1];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n + 1; j++)
                arr[i][j] = scan.nextInt();
        if (scan.hasNext())
            throw new TooMuchException("Чисел слишком много");
        return arr;
    }
    public static int det(int[][] matr){
        if (matr.length == 1)
            return matr[0][0];
        int sum = 0;
        for (int i = 0; i < matr.length; i++){
            int[][] tempMatr = cleanMat(matr, 0, i);
            int t = 0;
            if (i % 2 == 1)
                t = -1 * matr[0][i] * det(tempMatr);
            else
                t = matr[0][i] * det(tempMatr);
            sum += t;
        }
        return sum;
    }
    public static int[][] cleanMat(int[][] matr, int line, int row){
        int [][] arr = new int[matr.length - 1][matr.length - 1];
        for (int i = 0; i < line; i++){
            for (int j = 0; j < row; j++){
                arr[i][j] = matr[i][j];
            }
            for (int j = row + 1; j < matr.length; j++){
                arr[i][j - 1] = matr[i][j];
            }
        }
        for (int i = line + 1; i < matr.length; i++){
            for (int j = 0; j < row; j++){
                arr[i - 1][j] = matr[i][j];
            }
            for (int j = row + 1; j < matr.length; j++){
                arr[i - 1][j - 1] = matr[i][j];
            }
        }
        return arr;
    }
    public static int[][] changeMatr(int[][] matr, int row){
        int[][] chM = new int[matr.length][matr.length];
        for (int i = 0; i < matr.length; i++)
            for(int j = 0; j < matr.length; j++)
                if (j != row)
                    chM[i][j] = matr[i][j];
                else
                    chM[i][j] = matr[i][matr.length];
        return chM;
    }
    public static double[] solveSystem(int[][] matr) throws Exception{
        double[] ans = new double[matr.length];
        int[][] newMatr = new int[matr.length][matr.length];
        for (int i = 0; i < matr.length; i++)
            for(int j = 0; j < matr.length; j++)
                newMatr[i][j] = matr[i][j];
        int[][] tempMatr;
        int deter = det(newMatr);
        if (deter == 0)
            throw new Exception("Определитель матрицы равен нулю");
        for (int i = 0; i < matr.length; i++) {
            tempMatr = changeMatr(matr, i);
            ans[i] = det(tempMatr) / (1. * deter);
        }
        return ans;
    }
}