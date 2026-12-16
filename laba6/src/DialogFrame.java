import java.awt.event.*;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.stream.Collectors;
import javax.swing.*;

public class DialogFrame extends JFrame implements ActionListener{
    protected JButton reader;
    protected JButton exec;
    protected JButton exec2;
    protected JButton addStud;
    protected JTextArea outputRead, outputExec, outputExec2;
    protected AbstractList<Result> list;
    private AbstractSet<String> ans;

    DialogFrame(String line){
        super(line);
        list = new ArrayList<>();
        ans = new TreeSet<>();
        setLayout(new GridLayout(5, 2, 10, 10));
        reader = new JButton("Read File");
        reader.addActionListener(this);
        exec = new JButton("Process data");
        exec.addActionListener(this);
        exec2 = new JButton("Process data through Stream API");
        exec2.addActionListener(this);
        addStud = new JButton("Add student");
        addStud.addActionListener(this);
        add(new JLabel("Data in file:"));
        outputRead = new JTextArea("");
        outputExec = new JTextArea("");
        outputExec2 = new JTextArea("");
        outputRead.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        outputRead.setLineWrap(false);
        outputRead.setEditable(false);
        add(outputRead);
        outputExec.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        outputExec.setLineWrap(false);
        outputExec.setEditable(false);
        outputExec2.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        outputExec2.setLineWrap(false);
        outputExec2.setEditable(false);
        add(new JLabel("Data after processing:"));
        add(outputExec);
        add(reader);
        add(exec);
        add(exec2);
        add(outputExec2);
        add(addStud);
        ((JComponent)getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    void processData() throws ClassNotFoundException{
        if (list.isEmpty())
            throw new ClassNotFoundException("Нет входных данных!");
        Iterator<Result> iter = list.iterator();
        while (iter.hasNext())
            ans.add(iter.next().getSubject());
    }

    void processData2() throws ClassNotFoundException{
        if (list.isEmpty())
            throw new ClassNotFoundException("Нет входных данных!");
        ans = list.stream().map(Result::getSubject).collect(Collectors.toCollection(TreeSet::new));
    }

    void readData(String fileName) throws FileNotFoundException, InputMismatchException, NoSuchElementException, IllegalStateException {
        Scanner scan = new Scanner(new File(fileName));
        while (scan.hasNext()) {
            int a = scan.nextInt();
            String b = scan.next();
            String c = scan.next();
            int d = scan.nextInt();
            Result resTemp = new Result(a, b, c, d);
            list.add(resTemp);
        }
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == exec) {
                processData();
                StringBuffer sb = new StringBuffer();
                for (String item : ans)
                    sb.append(item + String.format("%n"));
                outputExec.setText(sb.toString());
            } else if(e.getSource() == exec2){
                processData2();
                StringBuffer sb = new StringBuffer();
                for (String item : ans)
                    sb.append(item + String.format("%n"));
                outputExec2.setText(sb.toString());
            } else if (e.getSource() == reader) {
                list.clear();
                ans.clear();
                outputRead.setText("");
                outputExec.setText("");
                outputExec2.setText("");
                JFileChooser fileOpener = new JFileChooser("C:\\java\\laba6\\src");
                int res = fileOpener.showOpenDialog(this);
                if (res == JFileChooser.APPROVE_OPTION) {
                    readData(fileOpener.getSelectedFile().getAbsolutePath());
                    StringBuffer sb = new StringBuffer();
                    for (Result item : list)
                        sb.append(item.toString());
                    outputRead.setText(sb.toString());
                } else {
                    throw new ClassNotFoundException("Не выбран файл для чтения!");
                }
            } else if(e.getSource() == addStud){
                addStudFrame frame2 = new addStudFrame("Adding student");
                frame2.setSize(1000, 800);
                frame2.setVisible(true);
            }
        }
        catch (InputMismatchException ex) {
            JOptionPane.showMessageDialog(null, "Данные некорректны!", "Внимание", JOptionPane.WARNING_MESSAGE);
        }
        catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Внимание", JOptionPane.WARNING_MESSAGE);
        }
        catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Файл не найден!", "Внимание", JOptionPane.WARNING_MESSAGE);
        }
        catch (NoSuchElementException ex) {
            JOptionPane.showMessageDialog(null, "Недостаточно входных данных!", "Внимание", JOptionPane.WARNING_MESSAGE);
        }
        catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(null, "Сканнер закрыт! Как ты эту ошибку споймал?", "Внимание", JOptionPane.WARNING_MESSAGE);
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Внимание", JOptionPane.WARNING_MESSAGE);
        }
    }




    public class addStudFrame extends JFrame implements ActionListener {
        protected JButton okey;
        protected JButton cancel;
        private JTextArea inputId, inputSurname, inputSub, inputMark;

        addStudFrame(String line) {
            super(line);
            setLayout(new GridLayout(5, 2, 10, 10));
            okey = new JButton("Add");
            okey.addActionListener(this);
            cancel = new JButton("Cancel");
            cancel.addActionListener(this);
            add(new JLabel("Insert cardID:"));
            inputId = new JTextArea("");
            add(inputId);
            add(new JLabel("Insert surname:"));
            inputSurname = new JTextArea("");
            add(inputSurname);
            add(new JLabel("Insert subject:"));
            inputSub = new JTextArea("");
            add(inputSub);
            add(new JLabel("Insert mark:"));
            inputMark = new JTextArea("");
            add(inputMark);
            add(okey);
            add(cancel);
            ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        }

        public void actionPerformed(ActionEvent e) {
            try {
                if (e.getSource() == okey) {
                    boolean b1 = inputId.getText().isEmpty();
                    boolean b2 = inputId.getText().isEmpty();
                    boolean b3 = inputId.getText().isEmpty();
                    boolean b4 = inputId.getText().isEmpty();
                    if (b1 || b2 || b3 || b4)
                        throw new ClassNotFoundException("Некоторые поля пустые");
                    int cardId = Integer.parseInt(inputId.getText());
                    String sur = inputSurname.getText();
                    String sub = inputSub.getText();
                    int mark = Integer.parseInt(inputMark.getText());
                    list.add(new Result(cardId, sur, sub, mark));
                    outputRead.setText("");
                    StringBuffer sb = new StringBuffer();
                    for (Result item : list)
                        sb.append(item.toString());
                    outputRead.setText(sb.toString());
                    this.dispose();
                } else if(e.getSource() == cancel){
                    this.dispose();
                }
            }
            catch(ClassNotFoundException ex){
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Внимание", JOptionPane.WARNING_MESSAGE);
            }
            catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Введены не числа", "Внимание", JOptionPane.WARNING_MESSAGE);
            }
            catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Внимание", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

}