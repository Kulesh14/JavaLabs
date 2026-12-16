public class MyNumber implements Comparable<MyNumber>{
    Number value;
    MyNumber(Number num){
        value = num;
    }

    @Override
    public int compareTo(MyNumber o) {
        double d1, d2;
        d1 = value.doubleValue();
        d2 = o.value.doubleValue();
        if (Math.abs(d1 - d2) <= 0.000000000001)
            return 0;
        if (d1 < d2)
            return -1;
        return 1;
    }

    @Override
    public String toString() {
        return value.toString();
    }
}