import java.io.FileNotFoundException;
import java.io.IOException;

public class Main{
    public static void main(String args[]){
        try {
            Series linear = new Linear(2, 4, 2);
            linear.saveToFile("C:\\java\\laba5\\src\\output.txt");
            System.out.println(linear.calculateSum());

            Series expon = new Exponential(3, 1.2, 2);
            expon.saveToFile("C:\\java\\laba5\\src\\outputExp.txt");
            System.out.printf("%.4f%n",expon.calculateSum());

            Series inf = new Infinite(3, 0.4, 10);
            inf.saveToFile("C:\\java\\laba5\\src\\outputInf.txt");
            System.out.printf("%.4f",inf.calculateSum());
        }
        catch (FileNotFoundException e){
            System.err.println("Файл не найден");
        }
        catch(IOException e){
            System.err.println("Ошибка чтения");
        }
        catch(RuntimeException e){
            System.err.println(e.getMessage());
        }
    }
}