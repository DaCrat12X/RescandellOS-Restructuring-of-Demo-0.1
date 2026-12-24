import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class Agent205 {
     public class FieldGuard {
       public static Point pont;

        public static Point getCenter() {
            return GraphicsEnvironment.getLocalGraphicsEnvironment().getCenterPoint();
        }

            public static JPanel program(Color background,Rectangle rectangle,LayoutManager layout){
              JPanel msgPanel = new JPanel();
                msgPanel.setLayout(layout);
               msgPanel.setBounds(rectangle);
                msgPanel.setVisible(true);
                msgPanel.setBackground(background);

                msgPanel.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        pont = e.getPoint();
                    }
                });

                msgPanel.addMouseMotionListener(new MouseMotionAdapter() {
                                                    @Override
                                                    public void mouseDragged(MouseEvent e) {
                                                           int x = msgPanel.getX();
                                                           int y = msgPanel.getY();

                                                        int getX = e.getX() - pont.x;
                                                        int getY = e.getY() - pont.y;

                                                        msgPanel.setLocation(x + getX,y + getY);
                                                    }
                                                });
                return msgPanel;
            }

         public static void close(Thread thDelete,String address,boolean isKillTask,JPanel panel,JFrame del){
              if (isKillTask) {
                  bootTrap.getAgent258().deleteTask(address,thDelete);
              }

              del.remove(panel);
              del.repaint();
         }
    }
}
