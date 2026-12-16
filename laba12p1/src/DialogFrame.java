import java.awt.event.*;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;
import java.util.*;
import java.util.stream.Collectors;
import javax.swing.*;

public class DialogFrame<T, V> extends JFrame implements ActionListener{
    private MyController<T, V> controler;
    private MyArea<T, V> view;
    private MyMap<T, V> model;
    private JButton add;
    private JButton minus;
    private JTextField key;
    private JTextField value;
    private JPanel panel;
    private Class<T> keyClass;
    private Class<V> valueClass;

    DialogFrame(String line, Class<T> t1, Class<V> t2){
        super(line);
        keyClass = t1;
        valueClass = t2;
        model = new MyMap<T, V>();
        view = new MyArea<T, V>();
        view.setFont(new Font("Lobster", Font.BOLD, 30));
        view.setEditable(false);
        view.setModel(model);
        controler = new MyController<T, V>() {
            private MyMap<T, V> inerModel;
            private MyView<T, V> inerView;
            @Override
            public void add(T a, V b) {
                inerModel.put(a, b);
                notifyView();
                //System.out.println(inerModel.toString());
            }

            @Override
            public void notifyView() {
                inerView.refreshAll();
            }

            @Override
            public void setModel(MyMap<T, V> model) {
                inerModel = model;
            }

            @Override
            public void setView(MyView<T, V> view) {
                inerView = view;
            }

            @Override
            public void clearAll() {
                inerModel.clear();
                notifyView();
            }
        };
        setLayout(new GridLayout(2, 1));
        JScrollPane scroll = new JScrollPane(view);
        add(scroll);

        controler.setModel(model);
        controler.setView(view);

        panel = new JPanel(new GridLayout(3, 2, 10, 10));
        add = new JButton("Add pair");
        add.addActionListener(this);
        minus = new JButton("Clear all");
        minus.addActionListener(this);
        key = new JTextField();
        value = new JTextField();
        panel.add(new JLabel("Key:"));
        panel.add(key);
        panel.add(new JLabel("Value:"));
        panel.add(value);
        panel.add(add);
        panel.add(minus);
        add(panel);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == add) {
                String tKey = key.getText();
                String tValue = value.getText();
                if (tKey.isEmpty() || tValue.isEmpty())
                    throw new ClassCastException("Ты не ввёл данные!");
                T keyka;
                V valka;
                try {
                    if (keyClass == String.class)
                        keyka = (T) tKey;
                    else
                        keyka = (T) keyClass.getMethod("valueOf", String.class).invoke(null, tKey);
                    if (valueClass == String.class)
                        valka = (V) tValue;
                    else
                        valka = (V) valueClass.getMethod("valueOf", String.class).invoke(null, tValue);
                } catch(NoSuchMethodException | InvocationTargetException | IllegalAccessException ex){
                    throw new ClassCastException("Передан не тот тип данных");
                }
                controler.add(keyka, valka);
            } else if(e.getSource() == minus){
                controler.clearAll();
            }
        }
        catch (NoSuchElementException | ClassCastException | NullPointerException | IndexOutOfBoundsException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Внимание", JOptionPane.WARNING_MESSAGE);
        }
    }

}