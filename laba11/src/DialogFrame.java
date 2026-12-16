import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

class DialogFrame extends JFrame implements Subject, KeyListener {
    ArrayList<Observer> observers;
    LabelKey lKey;
    LabelLog lLog;
    JScrollPane scrollLog;
    DialogFrame(String line){
        super(line);
        setLayout(new GridLayout(1, 2));
        lKey = new LabelKey();
        lLog = new LabelLog();
        scrollLog = new JScrollPane(lLog);
        lLog.setEditable(false);
        observers = new ArrayList<>();
        attach(lKey);
        attach(lLog);
        this.add(lKey);
        this.add(scrollLog);
        lKey.addKeyListener(this);
        lLog.addKeyListener(this);
        scrollLog.addKeyListener(this);
    }
    @Override
    public void notify(String str) {
        for (int i = 0; i < observers.size(); i++)
            observers.get(i).update(str);
    }

    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    @Override
    public void detach() {
        if(!observers.isEmpty())
            observers.removeLast();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        String str = KeyEvent.getKeyText(e.getKeyCode());
        notify(str);
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
}