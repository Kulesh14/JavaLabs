import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class z2 {
    public static void main(String[] args){
        try {
            int[][] matr = readMatrix(args[0]);
            double[][] ans = revMatrix(matr);
            for (int i = 0; i < matr.length; i++) {
                for (int j = 0; j < matr.length; j++)
                    System.out.printf("%.3f ", ans[i][j]);
                System.out.printf("%n");
            }
        }
        catch (InputMismatchException e){
            System.err.println("Введены не числа");
        }
        catch (IllegalStateException e){
            System.err.println("Сканер зкакрыт");
        }
        catch (NoSuchElementException e){
            System.err.println("Чисел слишком мало");
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
    public static int[][] readMatrix(String fileName) throws IllegalStateException, NoSuchElementException, InputMismatchException, FileNotFoundException, TooMuchException {
        Scanner scan = new Scanner(new File(fileName));
        int n = scan.nextInt();
        int[][] arr = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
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
    public static double[][] revMatrix(int[][] matr) throws Exception{
        int deter = det(matr);
        if (deter == 0)
            throw new Exception("Определитель матрицы равен нулю");
        double [][] arr = new double[matr.length][matr.length];
        int[][] tempMatr;
        for(int i = 0; i < matr.length; i++)
            for (int j = 0; j < matr.length; j++) {
                tempMatr = cleanMat(matr, i, j);
                if ((i + j) % 2 == 0)
                    arr[j][i] = det(tempMatr);
                else
                    arr[j][i] = -det(tempMatr);
            }
        for(int i = 0; i < matr.length; i++)
            for (int j = 0; j < matr.length; j++)
                arr[i][j] = arr[i][j] / deter;
        return arr;
    }
}
