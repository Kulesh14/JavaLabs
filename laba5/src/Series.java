import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public abstract class Series{
    private int elCount;
    private double step, firstEl;
    public Series(double firstEl, double step, int elCount){
        this.firstEl = firstEl;
        this.step = step;
        this.elCount = elCount;
    }

    public double getFEl(){
        return firstEl;
    }

    public double getS(){
        return step;
    }

    public int getC(){
        return elCount;
    }

    public abstract double calculate(int j);

    public double calculateSum(){
        double ans = 0;
        for (int i = 0; i < elCount; i++){
            double temp = calculate(i);
            ans += temp;
        }
        return ans;
    }

    @Override
    public String toString() {
        StringBuffer ans = new StringBuffer();
        for (int i = 0; i < elCount; i++){
            ans.append(calculate(i));
            ans.append(" ");
        }
        return ans.toString();
    }

    public void saveToFile(String filename) throws FileNotFoundException, IOException {
        try(FileWriter fw = new FileWriter(filename)){
            fw.write(this.toString() +"\nСумма прогрессии: " + String.format("%.4f", this.calculateSum()));
        }
    }
}
