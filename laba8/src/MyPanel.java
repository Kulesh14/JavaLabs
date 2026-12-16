import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

public class MyPanel extends JPanel {
    BufferedImage image;
    Graphics gr;
    private int prevX, prevY;
    MyPanel(int x, int y){
        image = new BufferedImage(x, y, BufferedImage.TYPE_INT_ARGB);
        super(null);
        super.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        super.setPreferredSize(new Dimension(x, y));
        gr = image.getGraphics();
        gr.setColor(Color.BLACK);
        prevX = -1;
        prevY = -1;
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setPrevX(e.getX());
                setPrevY(e.getY());
            }

            /**@Override
            public void mouseClicked(MouseEvent e) {
            gr.fillRect(e.getX(), e.getY(), 3, 3);
            repaint();
            }**/
            @Override
            public void mouseClicked(MouseEvent e) {
                gr.fillRect(e.getX(), e.getY(), 3, 3);
                Graphics tempG = getGraphics();
                tempG.setColor((gr.getColor()));
                tempG.fillRect(e.getX(), e.getY(), 3, 3);
            }
            /**@Override
            public void mouseReleased(MouseEvent e) {
            if(getPrevX() != -1 && getPrevY() != -1) {
            gr.drawLine(e.getX(), e.getY(), getPrevX(), getPrevY());
            repaint();
            }
            setPrevX(-1);
            setPrevY(-1);
            }**/
            @Override
            public void mouseReleased(MouseEvent e) {
                if(getPrevX() != -1 && getPrevY() != -1) {
                    gr.drawLine(e.getX(), e.getY(), getPrevX(), getPrevY());
                    Graphics tempG = getGraphics();
                    tempG.setColor((gr.getColor()));
                    tempG.drawLine(e.getX(), e.getY(), getPrevX(), getPrevY());
                }
                setPrevX(-1);
                setPrevY(-1);
            }
        });
        this.addMouseMotionListener(new MouseAdapter() {

            /**@Override
            public void mouseDragged(MouseEvent e) {
            if (prevX == -1 && prevY == -1) {
            prevX = e.getX();
            prevY = e.getY();
            } else {
            panel.gr.drawLine(e.getX(), e.getY(), prevX, prevY);
            panel.repaint();
            prevX = e.getX();
            prevY = e.getY();
            }
            }**/
            @Override
            public void mouseDragged(MouseEvent e) {
                if (getPrevX() == -1 && getPrevY() == -1) {
                    setPrevX(e.getX());
                    setPrevY(e.getY());
                } else {
                    gr.drawLine(e.getX(), e.getY(), getPrevX(), getPrevY());
                    Graphics tempG = getGraphics();
                    tempG.setColor((gr.getColor()));
                    tempG.drawLine(e.getX(), e.getY(), getPrevX(),getPrevY());
                    setPrevX(e.getX());
                    setPrevY(e.getY());
                }
            }
        });
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, null);
    }

    public void setPrevX(int prevX) {
        this.prevX = prevX;
    }

    public void setPrevY(int prevY) {
        this.prevY = prevY;
    }

    public int getPrevX() {
        return prevX;
    }

    public int getPrevY() {
        return prevY;
    }
}