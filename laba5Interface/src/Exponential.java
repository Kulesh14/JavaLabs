public class Exponential extends Series{
    public Exponential(double firstEl, double step, int elCount){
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
        if (Math.abs(1 - st) <= 0.0000000001)
            throw new RuntimeException("Шаг геометрической прогресси должен отличаться от 1");
        double stInPow = 1;
        double n = this.getC();
        for(int i = 0; i < n; i++)
            stInPow *= st;

        return this.getFEl() * (stInPow - 1) / (st - 1);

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