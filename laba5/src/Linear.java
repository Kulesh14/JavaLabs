public class Linear extends Series{
    public Linear(double firstEl, double step, int elCount){
        super(firstEl, step, elCount);
    }

    @Override
    public double calculate(int j) {
        return this.getFEl() + this.getS() * j;
    }

    @Override
    public double calculateSum() {
        return (2 * this.getFEl() + this.getS() * (this.getC() - 1)) / 2 * this.getC();
    }
}