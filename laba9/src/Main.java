import java.awt.event.*;
import java.awt.*;
import javax.swing.*;
//18.11 если изменения 2.12 иначе 25

public class Main{
    public static void main(String args[]){
        JTabbedPane tabs = new JTabbedPane();
        JFrame frame = new JFrame("laba9");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ListPanel panel1 = new ListPanel();
        ButtonPanel panel2 = new ButtonPanel(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        RadioPanel panel3 = new RadioPanel();
        tabs.addTab("List", panel1);
        tabs.addTab("Buttons", panel2);
        tabs.addTab("Radio", panel3);
        frame.add(tabs);
        frame.setSize(800, 600);
        frame.setVisible(true);
    }
}