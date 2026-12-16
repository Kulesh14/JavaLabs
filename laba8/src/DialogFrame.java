import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class DialogFrame extends JFrame implements ActionListener{
    private JButton buttonR, buttonG, buttonB, buttonCol, buttonSave, buttonLoad;
    private MyPanel panel;
    DialogFrame(String line){
        super(line);
        setLayout(new BorderLayout());
        buttonR = new JButton("Red");
        buttonG = new JButton("Green");
        buttonB = new JButton("Blue");
        buttonCol = new JButton("Select color");
        buttonLoad = new JButton("Open file");
        buttonSave = new JButton("Save to file");
        buttonR.addActionListener(this);
        buttonG.addActionListener(this);
        buttonB.addActionListener(this);
        buttonCol.addActionListener(this);
        buttonLoad.addActionListener(this);
        buttonSave.addActionListener(this);

        panel = new MyPanel(700, 1000);
        JScrollPane sp = new JScrollPane();
        sp.setViewportView(panel);
        Panel butColPanel = new Panel(new GridLayout(1, 4, 10, 10));
        butColPanel.add(buttonR);
        butColPanel.add(buttonG);
        butColPanel.add(buttonB);
        butColPanel.add(buttonCol);
        add(sp, BorderLayout.CENTER);
        add(butColPanel, BorderLayout.SOUTH);
        Panel butFilePanel = new Panel(new GridLayout(1, 2, 10, 10));
        butFilePanel.add(buttonLoad);
        butFilePanel.add(buttonSave);
        add(butFilePanel, BorderLayout.NORTH);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == buttonB)
                panel.gr.setColor(Color.BLUE);
            else if (e.getSource() == buttonG)
                panel.gr.setColor(Color.GREEN);
            else if (e.getSource() == buttonR)
                panel.gr.setColor(Color.RED);
            else if (e.getSource() == buttonCol) {
                Color tempCol = JColorChooser.showDialog(this, "Choose color", panel.gr.getColor());
                panel.gr.setColor(tempCol);
            } else if (e.getSource() == buttonSave) {
                JFileChooser fileC = new JFileChooser("C:\\java\\laba8\\src");
                if (fileC.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                    File file = fileC.getSelectedFile();
                    String fpath = file.getAbsolutePath();
                    if (!fpath.toLowerCase().endsWith(".png")) {
                        file = new File(fpath + ".png");
                    }
                    if (ImageIO.write(panel.image, "png", file)) {
                        JOptionPane.showMessageDialog(this, "Рисунок сохранён");
                    } else {
                        JOptionPane.showMessageDialog(this, "Ошибка: формат не поддерживается.", "Ошибка", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else if (e.getSource() == buttonLoad) {
                JFileChooser fileC = new JFileChooser("C:\\java\\laba8\\src");
                if (fileC.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                    File file = fileC.getSelectedFile();
                    BufferedImage loadedImage = ImageIO.read(file);
                    if (loadedImage != null) {
                        panel.image = loadedImage;
                        panel.gr = panel.image.getGraphics();
                        panel.gr.setColor(Color.BLACK);
                        panel.repaint();

                        JOptionPane.showMessageDialog(this, "Изображение загружено");
                    } else {
                        JOptionPane.showMessageDialog(this, "Не удалось распознать формат изображения.", "Ошибка", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } catch (IOException ex){
            JOptionPane.showMessageDialog(this, "Ошибка при записи/чтении файла", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
}