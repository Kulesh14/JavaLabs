import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

class TooMuchException extends RuntimeException{
    public TooMuchException(){
        super();
    }
    public TooMuchException(String Message){
        super(Message);
    }
}

public class Example2 {
    public static void main(String[] args){
        try {
            int[][] ans = readMatrix(args[0]);
            for(int i = 0; i < ans.length; i++) {
                for (int j = 0; j < ans.length; j++)
                    System.out.printf("%d ", ans[i][j]);
                System.out.println();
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
}
