import java.awt.event.*;
import java.awt.*;
import javax.swing.*;

public class Main{
    public static void main(String args[]){
        DialogFrame frame = new DialogFrame("");
        frame.setDefaultCloseOperation(DialogFrame.EXIT_ON_CLOSE);

        frame.setSize(1000, 800);
        frame.setVisible(true);
    }
}