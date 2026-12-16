import java.io.FileNotFoundException;
import java.io.IOException;
import java.awt.event.*;
import java.awt.*;
import javax.swing.*;

public class Main{
    public static void main(String args[]){
        SeriesFrame frame = new SeriesFrame("Series");
        frame.setDefaultCloseOperation(SeriesFrame.EXIT_ON_CLOSE);

        frame.setSize(500, 400);
        frame.setVisible(true);
    }
}