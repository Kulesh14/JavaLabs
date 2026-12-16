public class Chicken implements Comparable<Chicken>{
    int age;
    double mass;
    Chicken(int a, double b){
        age = a;
        mass = b;
    }

    @Override
    public int compareTo(Chicken o) {
        if (Math.abs(mass - o.mass) <= 0.000000001){
            return age - o.age;
        }
        if (mass < o.mass)
            return -1;
        return 1;
    }

    @Override
    public String toString() {
        String ans = Double.toString(mass) + " кг " + Integer.toString(age) + " лет |";
        return ans;
    }
}