import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DialogFrame extends JFrame{
    private JButton button;
    private JPanel panel;
    private JLabel label;
    int dx = 0, dy = 0;
    DialogFrame(String line){
        super(line);
        setLayout(new BorderLayout());
        button = new JButton("Button");
        panel = new JPanel(null);
        label = new JLabel(String.format("X:%d; Y:%d", 0, 0));
        label.setFont(new Font("Times New Roman", Font.BOLD, 30));
        add(panel, BorderLayout.CENTER);
        add(label, BorderLayout.SOUTH);
        panel.add(button);
        button.setBounds(panel.getX(), panel.getY(), 100, 50);
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                button.setLocation(e.getX(), e.getY());
            }
        });
        panel.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                label.setText(String.format("X:%4d; Y:%4d", e.getX(), e.getY()));
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                label.setText(String.format("X:%4d; Y:%4d", e.getX(), e.getY()));
            }
        });
        button.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                dx = e.getX();
                dy = e.getY();
                label.setText(String.format("X:%4d; Y:%4d", button.getX() + dx, button.getY() + dy));
            }

            //(e.getModifiersEx() & MouseEvent.CTRL_DOWN_MASK) != 0
            @Override
            public void mouseDragged(MouseEvent e) {
                if (e.isControlDown()) {
                    button.setLocation(button.getX() + e.getX() - dx, button.getY() + e.getY() - dy);
                }
                label.setText(String.format("X:%4d; Y:%4d", button.getX() + e.getX(), button.getY() + e.getY()));
            }
        });

        button.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if(e.getKeyChar() != '\u0008')
                    button.setText(button.getText() + e.getKeyChar());
                else
                    try {
                        button.setText(button.getText().substring(0, button.getText().length() - 1));
                    }
                    catch (IndexOutOfBoundsException ex){
                        JOptionPane.showMessageDialog(null, "Вот что ты удаляешь?", "Внимание", JOptionPane.WARNING_MESSAGE);
                    }
            }
        });
    }
}