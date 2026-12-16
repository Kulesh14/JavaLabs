import java.util.Comparator;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;

public class Chicken implements Comparable<Chicken>{
    int age;
    double mass;
    Chicken(int a, double b){
        age = a;
        mass = b;
    }

    public double getMass() {
        return mass;
    }

    public int getAge() {
        return age;
    }

    @Override
    public int compareTo(Chicken o) {
        return Comparator.comparingDouble(Chicken::getMass).thenComparingInt(Chicken::getAge).compare(this, o);
    }

    @Override
    public String toString() {
        String ans = Double.toString(mass) + " кг " + Integer.toString(age) + " лет |";
        return ans;
    }
}