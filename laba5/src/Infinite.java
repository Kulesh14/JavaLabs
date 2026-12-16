public class Infinite extends Series{
    public Infinite(double firstEl, double step, int elCount){
        super(firstEl, step, elCount);
    }

    @Override
    public double calculate(int j) {
        double temp = this.getFEl();
        double st = this.getS();
        for (int i = 0; i < j; i++)
            temp *= st;
        return temp;
    }

    @Override
    public double calculateSum() throws RuntimeException{
        double st = this.getS();
        if (Math.abs(1 - st) <= 0.0000000001 || st <= 0 || st >= 1)
            throw new RuntimeException("Шаг бесконечно убывающей геометрической прогрессии некорректен");
        return this.getFEl() / (1 - this.getS());
    }

    @Override
    public String toString() {
        StringBuffer ans = new StringBuffer();
        for (int i = 0; i < this.getC(); i++){
            ans.append(String.format("%.4f", calculate(i)));
            ans.append(" ");
        }
        return ans.toString();
    }
}