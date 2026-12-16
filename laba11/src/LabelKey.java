import javax.swing.*;
import java.awt.*;

class LabelKey extends JLabel implements Observer{
    LabelKey(){
        super();
        this.setText("");
        this.setFont(new Font("Times new Roman", Font.BOLD, 50));

    }

    @Override
    public void update(String str) {
        this.setText(str);
    }
}