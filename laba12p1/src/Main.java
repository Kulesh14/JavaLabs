import javax.swing.*;
import java.util.InputMismatchException;
import java.util.InvalidPropertiesFormatException;
import java.util.NoSuchElementException;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        DialogFrame<String, Integer> frame = new DialogFrame<String, Integer>("Passive Model", String.class, Integer.class);
        frame.setDefaultCloseOperation(DialogFrame.EXIT_ON_CLOSE);

        frame.setSize(1000, 800);
        frame.setVisible(true);
    }
}