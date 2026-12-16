import javax.swing.*;

public class MyArea<T, V> extends JTextArea implements MyView<T, V>, Observer{
    MyMap<T, V> inerModel;

    @Override
    public void setModel(MyMap<T, V> model) {
        inerModel = model;
    }

    @Override
    public void refreshAll() {
        setText(inerModel.toString());
    }

    @Override
    public void update() {
        refreshAll();
    }
}