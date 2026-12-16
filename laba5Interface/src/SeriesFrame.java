import java.awt.event.*;
import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.swing.*;

public class SeriesFrame extends JFrame implements ActionListener{
    protected JButton count;
    private JLabel output;
    private JTextField tf1, tf2,  tf3;
    private JComboBox<String> serBox;

    SeriesFrame(String line){
        super(line);
        setLayout(new GridLayout(6, 2, 10, 10));
        count = new JButton("Count");
        count.addActionListener(this);
        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        String[] serVar = {"Linear", "Exponential", "Infinite"};
        serBox = new JComboBox<>(serVar);
        add(new JLabel("Enter first element"));
        add(tf1);
        add(new JLabel("Enter step"));
        add(tf2);
        add(new JLabel("Enter number of elements"));
        add(tf3);
        add(new JLabel("Select series type"));
        add(serBox);
        add(new JLabel("First n elements of the series"));
        output = new JLabel("");
        add(output);
        add(count);
        ((JComponent)getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==count) {
            try{
                double fEl = Double.parseDouble(tf1.getText());
                double step = Double.parseDouble(tf2.getText());
                int nEl = Integer.parseInt(tf3.getText());
                Series sery;
                if (serBox.getSelectedIndex() == 0){
                    sery = new Linear(fEl, step, nEl);
                }
                else if (serBox.getSelectedIndex() == 1){
                    sery = new Exponential(fEl, step, nEl);
                }
                else{
                    sery = new Infinite(fEl, step, nEl);
                }
                output.setText(sery.toString());
                JFileChooser fileOpener = new JFileChooser("C:\\java\\laba5Interface\\src");
                int res = fileOpener.showOpenDialog(this);
                if (res == JFileChooser.APPROVE_OPTION){
                    sery.saveToFile(fileOpener.getSelectedFile().getAbsolutePath());
                }
                else{
                    throw new RuntimeException("Не выбран файл для выгрузки!");
                }
            }
            catch (FileNotFoundException ex){
                JOptionPane.showMessageDialog(null, "Файл не найден", "Внимание", JOptionPane.WARNING_MESSAGE);
            }
            catch(IOException ex){
                JOptionPane.showMessageDialog(null, "Ошибка чтения", "Внимание", JOptionPane.WARNING_MESSAGE);
            }
            catch (Exception ex){
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Внимание", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

}