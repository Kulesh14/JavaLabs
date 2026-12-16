import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ButtonPanel extends JPanel{
    private JPanel panelka;
    int n, m;
    String cashText;
    GeneralAdapter sluhach;

    ButtonPanel(int rows, int colomns){
        n = rows;
        m = colomns;
        super(new GridBagLayout());
        sluhach = new GeneralAdapter();
        panelka = new JPanel(new GridLayout(n, m));
        panelka.setPreferredSize(new Dimension(m * 100, n * 50));
        for (int i = 0; i < n; i++)
            for(int j = 0; j < m; j++){
                int chis = i * m + j + 1;
                JButton tempB = new JButton(Integer.toString(chis));
                tempB.setBackground(Color.GREEN);
                tempB.addMouseListener(sluhach);
                panelka.add(tempB);
            }

        this.add(panelka);
    }

    public class GeneralAdapter extends MouseAdapter{
        @Override
        public void mouseEntered(MouseEvent e) {
            JButton tempBN = (JButton) e.getComponent();
            tempBN.setBackground(Color.RED);
        }

        @Override
        public void mouseExited(MouseEvent e) {
            JButton tempBN = (JButton) e.getComponent();
            tempBN.setBackground(Color.GREEN);
        }

        @Override
        public void mousePressed(MouseEvent e) {
            JButton tempBN = (JButton) e.getComponent();
            cashText = tempBN.getText();
            tempBN.setText("Pressed!");
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            JButton tempBN = (JButton) e.getComponent();
            tempBN.setText(cashText);
        }
    }
}