import java.awt.event.*;
import java.awt.*;
import javax.swing.*;

public class Main{
    public static void main(String args[]){
        DialogFrame frame = new DialogFrame("laba11");
        frame.setDefaultCloseOperation(DialogFrame.EXIT_ON_CLOSE);

        frame.setSize(800, 600);
        frame.setVisible(true);
    }
}