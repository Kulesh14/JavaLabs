import java.util.Comparator;

public class MyNumber implements Comparable<MyNumber>{
    Number value;
    MyNumber(Number num){
        value = num;
    }

    public double getValueD() {
        return value.doubleValue();
    }

    @Override
    public int compareTo(MyNumber o) {
        return Comparator.comparing(MyNumber::getValueD).compare(this, o);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}