import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

class NotSingleSolutionException extends RuntimeException{
    public NotSingleSolutionException(){
        super();
    }
    public NotSingleSolutionException(String Message){
        super(Message);
    }
}

public class z1 {
    public static void main(String[] args){
        try {
            int[][] matr = readMatrix(args[0]);
            double[] ans = solveTriangle(matr);
            for (int i = 0; i < ans.length; i++){
                System.out.printf("x%d = %.2f%n", i + 1, ans[i]);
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
        int[][] arr = new int[n][];
        for (int i = 0; i < n; i++)
            arr[i] = new int[n - i + 1];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < arr[i].length; j++)
                arr[i][j] = scan.nextInt();
        if (scan.hasNext())
            throw new TooMuchException("Чисел слишком много");
        return arr;
    }
    public static double[] solveTriangle(int[][] matr) throws NotSingleSolutionException{
        double[] ans = new double[matr.length];
        for (int i = matr.length - 1; i >= 0; i--){
            int endPoin = matr[i].length - 1;
            double sum = matr[i][endPoin];
            for (int j = 0; j < matr[i].length - 2; j++){
                endPoin--;
                double tempAdd = 1. * matr[i][endPoin] * ans[ans.length - j - 1];
                sum -= tempAdd;
            }
            double delimer = matr[i][endPoin - 1];
            if (delimer == 0)
                throw new NotSingleSolutionException("Решений либо нет, либо бесконечно много");
            double bAns = sum / delimer;
            ans[i]= bAns;
        }
        return ans;
    }
}
