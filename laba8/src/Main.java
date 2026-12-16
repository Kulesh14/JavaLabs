import java.awt.event.*;
import java.awt.*;
import javax.swing.*;
//11.11 если изменения 2.12  иначе 18.11

public class Main{
    public static void main(String args[]){
        DialogFrame frame = new DialogFrame("laba8");
        frame.setDefaultCloseOperation(DialogFrame.EXIT_ON_CLOSE);

        frame.setSize(800, 600);
        frame.setVisible(true);
    }
}