import javax.swing.*;
import java.util.InputMismatchException;
import java.util.InvalidPropertiesFormatException;
import java.util.NoSuchElementException;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        try {
            MyMap<Number, Number> crypto = new MyMap<Number, Number>();
            //crypto.putAll(null);
            Vector<String> keys = new Vector<String>();
            keys.add("BTC"); keys.add("ETH"); keys.add("GRAM");
            Vector<Number> vals = new Vector<Number>();
            vals.add(59659.7); vals.add((float)1673.85); vals.add((float)0.95);
            crypto.putAll(vals, vals);

            MyIterator<Number, Number> iter = crypto.createIterator();
            while(!iter.is_done()){
                GetType visitor = new GetType();
                iter.current_item().accept(visitor);
                iter.next();
                System.out.println(visitor.value);
            }
            GetType visitor = new GetType();
            iter.current_item().accept(visitor);
            System.out.println(visitor.value);

        } catch (InvalidPropertiesFormatException | NoSuchElementException | ClassCastException | NullPointerException | IndexOutOfBoundsException e) {
            System.err.println(e.getMessage());
        }
    }
}