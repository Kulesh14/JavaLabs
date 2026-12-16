import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ListPanel extends JPanel implements ActionListener {
    private JButton left, right;
    private JList<String> lisL, lisR;
    private DefaultListModel<String> lisModelL, lisModelR;
    private JPanel panelka, panelkaBut;

    ListPanel(){
        super(new GridBagLayout());
        panelka = new JPanel(new BorderLayout());
        panelkaBut = new JPanel(new BorderLayout());
        panelka.setPreferredSize(new Dimension(200, 200));
        left = new JButton("<");
        right = new JButton(">");
        lisModelL = new DefaultListModel<String>();
        lisModelR = new DefaultListModel<String>();
        lisL = new JList<String>(lisModelL);
        lisR = new JList<String>(lisModelR);
        lisModelL.addElement("Dollar");
        lisModelL.addElement("Euro");
        lisModelL.addElement("Byn");
        lisModelR.addElement("Bitcoin");
        lisModelR.addElement("Etherum");
        lisModelR.addElement("BNB");
        panelka.add(lisL, BorderLayout.WEST);
        panelka.add(lisR, BorderLayout.EAST);
        panelkaBut.add(right, BorderLayout.NORTH);
        panelkaBut.add(left, BorderLayout.SOUTH);
        panelka.add(panelkaBut, BorderLayout.CENTER);
        this.add(panelka);

        right.addActionListener(this);
        left.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == left){
            int[] arr = lisR.getSelectedIndices();
            for (int i = arr.length - 1; i >= 0; i--){
                lisModelL.addElement(lisModelR.get(arr[i]));
                lisModelR.remove(arr[i]);
            }
        }
        else if (e.getSource() == right){
            int[] arr = lisL.getSelectedIndices();
            for (int i = arr.length - 1; i >= 0; i--){
                lisModelR.addElement(lisModelL.get(arr[i]));
                lisModelL.remove(arr[i]);
            }
        }
    }
}