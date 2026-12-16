import javax.swing.*;
import java.util.*;
//25.11 если 2.12

public class Main {
    public static void main(String[] args) {
        try {
            //Map<Integer, Double> x = new HashMap<>();
            //x.put(5,3);
            MyMap<String, Double> crypto = new MyMap<String, Double>();
            //crypto.putAll(null);
            Vector<String> keys = new Vector<String>();
            keys.add("BTC"); keys.add("ETH"); keys.add("GRAM");
            Vector<Double> vals = new Vector<Double>();
            vals.add(59659.7); vals.add(1673.85); vals.add(0.95);
            crypto.putAll(keys, vals);
            //crypto.putAll("BTC", 59659.7, "ETH", 1673.85, 123, 123.1);
            System.out.println(crypto);
            crypto.put("TRX", 0.35);
            System.out.println(crypto);
            System.out.println(crypto.get("GRAM"));
            System.out.println("Размер словаря: " + crypto.size());
            System.out.println("Пуст ли словарь: " + crypto.isEmpty());
            crypto.clear();
            System.out.println("Пуст ли словарь: " + crypto.isEmpty());
            //MyIterator<String, Double> iter2 = crypto.createIterator();

            crypto.putAll(keys, vals);
            MyMap<String, Double> crypto2 = new MyMap<String, Double>();
            crypto2.putAll(keys, vals);
            System.out.println("Равны ли словари: " + crypto.equals(crypto2));
            crypto2.put("Dogecoin", 0.00001);
            System.out.println("Равны ли словари: " + crypto.equals(crypto2));

            JList<String> listik = new JList<String>(crypto2.forJList());
            ListModel<String> model = listik.getModel();
            for(int i = 0; i < model.getSize(); i++){
                System.out.println(model.getElementAt(i));
            }

            MyIterator<String, Double> iter = crypto2.createIterator();
            while(!iter.isDone()){
                String key = iter.currentItem().getKey();
                Double value = iter.currentItem().getValue();
                iter.next();
                System.out.println(key + " " + value);
            }
            String key = iter.currentItem().getKey();
            Double value = iter.currentItem().getValue();
            System.out.println(key + " " + value);
            //iter.next();

            key = iter.theFirst().getKey();
            value = iter.theFirst().getValue();
            System.out.println(key + " " + value);

        } catch (InvalidPropertiesFormatException | NoSuchElementException | ClassCastException | NullPointerException | IndexOutOfBoundsException e) {
            System.err.println(e.getMessage());
        }
    }
}