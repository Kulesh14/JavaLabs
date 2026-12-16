import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class DialogFrame extends JFrame implements ActionListener{
    private JButton button1;
    private JButton button2;
    private JLabel label;
    private Random rand;
    DialogFrame(String line){
        super(line);
        setLayout(null);
        rand = new Random();
        button1 = new JButton("Да");
        button2 = new JButton("Нет");
        label = new JLabel("Радует ли Вас размер стипендии?");
        button2.addActionListener(this);
        label.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(button1);
        add(button2);
        add(label);
        setSize(1000, 800);
        button1.setBounds(this.getWidth() / 2 - 100, this.getHeight() / 2 - 80, 90, 50);
        button2.setBounds(this.getWidth() / 2 + 10, this.getHeight() / 2 - 80, 90, 50);
        label.setBounds(this.getWidth() / 2 - 140, this.getHeight() / 2 - 120, 400, 30);
        button1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                int x, y;
                do {
                    x = rand.nextInt(910);
                    y = rand.nextInt(700);
                } while(e.getXOnScreen() >= x && e.getXOnScreen() <= x + 110 && e.getYOnScreen() >= y && e.getYOnScreen() <= y + 80);
                button1.setLocation(x, y);
            }
        });

    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == button2){
            JOptionPane.showMessageDialog(null, "Не ной", "Ответ", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}