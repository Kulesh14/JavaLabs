import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class z4 {
    public static void main(String[] args){
        try {
            int[][] matr = readMatrix(args[0]);
            int[][] miniMaxi = miniMaxiMatr(matr);
            System.out.println("Позиции локальных минимумов");
            for (int i = 0; i < matr.length; i++)
                for(int j = 0; j < matr[i].length; j++)
                    if (miniMaxi[i][j] == -1)
                        System.out.printf("(%d, %d)%n", i, j);
            System.out.println("Позиции локальных максимумов");
            for (int i = 0; i < matr.length; i++)
                for(int j = 0; j < matr[i].length; j++)
                    if (miniMaxi[i][j] == 1)
                        System.out.printf("(%d, %d)%n", i, j);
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
        int m = scan.nextInt();
        int[][] arr = new int[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                arr[i][j] = scan.nextInt();
        if (scan.hasNext())
            throw new TooMuchException("Чисел слишком много");
        return arr;
    }
    public static int[][] miniMaxiMatr(int[][] matr){
        int[][] ans = new int[matr.length][matr[0].length];
        for (int i = 0; i < matr.length; i++)
            for (int j = 0; j < matr[i].length; j++){
                boolean left = (j - 1 >= 0);
                boolean right = (j + 1 < matr[i].length);
                boolean top = (i - 1 >= 0);
                boolean bottom = (i + 1 < matr.length);
                boolean mini = true;
                boolean maxi = true;
                if (top) {
                    if (!(matr[i - 1][j] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i - 1][j] > matr[i][j]))
                        mini = false;
                    if(left){
                        if (!(matr[i - 1][j - 1] < matr[i][j]))
                            maxi = false;
                        if (!(matr[i - 1][j - 1] > matr[i][j]))
                            mini = false;
                    }
                    if(right){
                        if (!(matr[i - 1][j + 1] < matr[i][j]))
                            maxi = false;
                        if (!(matr[i - 1][j + 1] > matr[i][j]))
                            mini = false;
                    }
                }
                if (bottom) {
                    if (!(matr[i + 1][j] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i + 1][j] > matr[i][j]))
                        mini = false;
                    if(left){
                        if (!(matr[i + 1][j - 1] < matr[i][j]))
                            maxi = false;
                        if (!(matr[i + 1][j - 1] > matr[i][j]))
                            mini = false;
                    }
                    if(right){
                        if (!(matr[i + 1][j + 1] < matr[i][j]))
                            maxi = false;
                        if (!(matr[i + 1][j + 1] > matr[i][j]))
                            mini = false;
                    }
                }
                if (left) {
                    if (!(matr[i][j - 1] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i][j - 1] > matr[i][j]))
                        mini = false;
                }
                if (right) {
                    if (!(matr[i][j + 1] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i][j + 1] > matr[i][j]))
                        mini = false;
                }

                if (mini)
                    ans[i][j] = -1;
                else
                    if (maxi)
                        ans[i][j] = 1;
                    else
                        ans[i][j] = 0;
            }
        return ans;
    }

    public static int[][] miniMaxiMatr2(int[][] matr){
        int[][] ans = new int[matr.length][matr[0].length];
        for (int i = 0; i < matr.length; i++)
            for (int j = 0; j < matr[i].length; j++){
                boolean mini = true;
                boolean maxi = true;
                try {
                    if (!(matr[i - 1][j] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i - 1][j] > matr[i][j]))
                        mini = false;
                } catch (Exception e) {
                }
                try {
                    if (!(matr[i - 1][j - 1] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i - 1][j - 1] > matr[i][j]))
                        mini = false;
                } catch (Exception e) {
                }
                try {
                    if (!(matr[i - 1][j + 1] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i - 1][j + 1] > matr[i][j]))
                        mini = false;
                } catch (Exception e) {
                }
                try {
                    if (!(matr[i + 1][j] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i + 1][j] > matr[i][j]))
                        mini = false;
                } catch (Exception e) {
                }
                try {
                    if (!(matr[i][j + 1] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i][j + 1] > matr[i][j]))
                        mini = false;
                } catch (Exception e) {
                }
                try {
                    if (!(matr[i + 1][j - 1] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i + 1][j - 1] > matr[i][j]))
                        mini = false;
                } catch (Exception e) {
                }
                try {
                    if (!(matr[i + 1][j + 1] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i + 1][j + 1] > matr[i][j]))
                        mini = false;
                } catch (Exception e) {
                }
                try {
                    if (!(matr[i][j - 1] < matr[i][j]))
                        maxi = false;
                    if (!(matr[i][j - 1] > matr[i][j]))
                        mini = false;
                } catch (Exception e) {
                }
                if (mini)
                    ans[i][j] = -1;
                else
                if (maxi)
                    ans[i][j] = 1;
                else
                    ans[i][j] = 0;
            }
        return ans;
    }
}
