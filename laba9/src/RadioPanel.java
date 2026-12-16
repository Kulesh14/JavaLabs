import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Vector;

public class RadioPanel extends JPanel{
    private JPanel panelka;
    private ButtonGroup bg;
    private ImageIcon iBasic, iChosen, iOver, iPress;

    RadioPanel(){
        super(new GridBagLayout());
        iBasic = new ImageIcon("C:\\java\\laba9\\src\\base.png");
        Image changedBasic = iBasic.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
        iBasic = new ImageIcon(changedBasic);
        iChosen = new ImageIcon("C:\\java\\laba9\\src\\bitcoin.png");
        Image changedChosen = iChosen.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
        iChosen = new ImageIcon(changedChosen);
        iOver = new ImageIcon("C:\\java\\laba9\\src\\koshel.png");
        Image changedOver = iOver.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
        iOver = new ImageIcon(changedOver);
        iPress = new ImageIcon("C:\\java\\laba9\\src\\anonym.png");
        Image changedPress = iPress.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
        iPress = new ImageIcon(changedPress);

        bg = new ButtonGroup();
        panelka = new JPanel(new GridLayout(2, 2));
       // panelka.setPreferredSize(new Dimension(200, 200));
        Vector<String> crypto = new Vector<String>(Arrays.asList("Bitcoin", "Etherum", "BNB", "Dogecoin"));
        for (int i =0; i < crypto.size(); i++){
            JRadioButton but = new JRadioButton(crypto.elementAt(i));
            but.setIcon(iBasic);
            but.setSelectedIcon(iChosen);
            but.setRolloverIcon(iOver);
            but.setPressedIcon(iPress);
            bg.add(but);
            panelka.add(but);
        }
        this.add(panelka);
    }
}