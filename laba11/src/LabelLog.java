import javax.swing.*;

class LabelLog extends JTextArea implements Observer{
    LabelLog(){
        super();
        this.setText("");
    }

    @Override
    public void update(String str) {
        String temp = this.getText() + "Нажата клавиша \"" + str + "\"\n";
        this.setText(temp);
    }
}