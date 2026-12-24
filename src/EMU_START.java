import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;

public class EMU_START {
    public static Point pont;
    public static boolean isLoad = true;
   public static JFrame shell_frame = new JFrame("RescandellOS Shell");
   public static ArrayList<String> taskAddress = new ArrayList<>();
   boolean isCloseAnswer = false;

    public JFrame SHELL_(){
        shell_frame.getContentPane().setBackground(Color.BLACK);
        shell_frame.setLayout(null);
        shell_frame.setBounds(GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds());
        shell_frame.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);

        return shell_frame;
    }

    public boolean EMU_COMPILER() {
                 try {
                     OSMain.os.frameEmu.setUndecorated(true);
                     OSMain.os.frameEmu.setResizable(false);
                     OSMain.os.frameEmu.getContentPane().setBackground(Color.GREEN); //test background color
                     OSMain.os.frameEmu.setShape(new RoundRectangle2D.Double(
                             0, 0, 1920, 1080, 60, 60
                     ));
                     OSMain.os.frameEmu.setLayout(null);
                     OSMain.os.frameEmu.setVisible(false);
                     OSMain.os.frameEmu.setBounds(0, 0, 1920, 1080);

                     JButton buttonNotePad = new JButton("NotePad");
                     buttonNotePad.setBackground(new Color(231, 255, 0, 189));
                     buttonNotePad.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GREEN),"License app"));
                     buttonNotePad.setBounds(0,50,100,50);

                     buttonNotePad.addActionListener(new ActionListener() {
                         @Override
                         public void actionPerformed(ActionEvent e) {
                             String[] tS = {null};
                             Thread[] task = {null};

                             task[0] = Thread.startVirtualThread(new Runnable() {
                                 @Override
                                 public void run() {
                                      NotePad[] calculator = {null};
                                     JPanel panelCurrent = Agent205.FieldGuard.program(Color.YELLOW, new Rectangle(0, 0, 800, 800), null);

                                     panelCurrent.addMouseListener(new MouseAdapter() {
                                         @Override
                                         public void mouseClicked(MouseEvent e) {
                                             int i = -1;

                                             if (!isCloseAnswer) {
                                                 i = JOptionPane.showInternalConfirmDialog(null, "Действие было задержено!\nПодтвердите действие yes - выполнить действие/no - пропустить действие");
                                             }

                                             if (i == 0 || i == -1) {
                                                 Agent205.FieldGuard.close(task[0], tS[0], true, panelCurrent, OSMain.os.frameEmu);

                                                 task[0] = null;
                                                 tS[0] = null;
                                                 calculator[0] = null;

                                                 System.gc();
                                             }
                                         }
                                     });

                                     calculator[0] = new NotePad(panelCurrent);

                                     OSMain.os.frameEmu.add(panelCurrent);
                                     OSMain.os.frameEmu.repaint();
                                 }
                             });

                             tS[0] = bootTrap.getAgent258().loadTask(task[0]);

                             System.out.println(tS[0]);
                             taskAddress.add(tS[0]);
                         }
                     });
                     OSMain.os.frameEmu.add(buttonNotePad);

                     JButton buttonCalculator = new JButton("Calculator");
                     buttonCalculator.setBackground(new Color(0, 206, 255, 189));
                     buttonCalculator.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GREEN),"License app"));
                     buttonCalculator.setBounds(0,0,100,50);

                     buttonCalculator.addActionListener(new ActionListener() {
                         @Override
                         public void actionPerformed(ActionEvent e) {
                             String[] tS = {null};
                             Thread[] task = {null};

                             task[0] = Thread.startVirtualThread(new Runnable() {
                                 @Override
                                 public void run() {
                                     Calculator[] calculator = {null};
                                     JPanel panelCurrent = Agent205.FieldGuard.program(Color.cyan, new Rectangle(0, 0, 500, 500), null);

                                     panelCurrent.addMouseListener(new MouseAdapter() {
                                         @Override
                                         public void mouseClicked(MouseEvent e) {
                                             int i = -1;

                                             if (!isCloseAnswer) {
                                                 i = JOptionPane.showInternalConfirmDialog(null, "Действие было задержено!\nПодтвердите действие yes - выполнить действие/no - пропустить действие");
                                             }

                                             if (i == 0 || i == -1) {
                                                 Agent205.FieldGuard.close(task[0], tS[0], true, panelCurrent, OSMain.os.frameEmu);

                                                 task[0] = null;
                                                 tS[0] = null;
                                                 calculator[0] = null;

                                                 System.gc();
                                             }
                                         }
                                     });
                                      calculator[0] = new Calculator(panelCurrent);
                                     OSMain.os.frameEmu.add(panelCurrent);
                                     OSMain.os.frameEmu.repaint();
                                 }
                             });

                             tS[0] = bootTrap.getAgent258().loadTask(task[0]);

                             System.out.println(tS[0]);
                             taskAddress.add(tS[0]);
                         }
                     });
                     OSMain.os.frameEmu.add(buttonCalculator);

                     JMenuBar bar = new JMenuBar();
                     bar.setBounds(0,0,1920,50);

                     JMenu osNavigation = new JMenu("RescandellOS");

                     //osNavigation

                     JMenuItem item1_description = new JMenuItem("OS description");
                     item1_description.addActionListener(new ActionListener() {
                         @Override
                         public void actionPerformed(ActionEvent e) {
                            Thread[] task = {null};
                             String[] tS = {null};
                            task[0] = Thread.startVirtualThread(new Runnable() {
                                @Override
                                public void run() {
                                    JPanel panelCurrent = Agent205.FieldGuard.program(Color.cyan, new Rectangle(0, 0, 500, 500), null);
                                    JTextArea label = new JTextArea();
                                    label.setEditable(false);
                                    label.setBounds(0, 0, 500, 500);
                                    label.setFont(new Font("Monospaced", Font.BOLD, 22));
                                    label.setText("OS:RescandellOS" + System.lineSeparator() + "Version:5.0" + System.lineSeparator() + "Hot keys:F11 - hide/show");
                                    panelCurrent.add(label);

                                    label.addMouseListener(new MouseAdapter() {
                                        @Override
                                        public void mouseClicked(MouseEvent e) {
                                            int i = -1;

                                            if (!isCloseAnswer) {
                                              i = JOptionPane.showInternalConfirmDialog(null, "Действие было задержено!\nПодтвердите действие yes - выполнить действие/no - пропустить действие");
                                            }

                                            if (i == 0 || i == -1) {
                                                Agent205.FieldGuard.close(task[0], tS[0], true, panelCurrent, OSMain.os.frameEmu);

                                                task[0] = null;
                                                tS[0] = null;

                                                System.gc();
                                            }
                                        }
                                    });

                                    label.addMouseListener(new MouseAdapter() {
                                        @Override
                                        public void mousePressed(MouseEvent e) {
                                            pont = e.getPoint();
                                        }
                                    });

                                    label.addMouseMotionListener(new MouseMotionAdapter() {
                                        @Override
                                        public void mouseDragged(MouseEvent e) {
                                            int x = panelCurrent.getX();
                                            int y = panelCurrent.getY();

                                            int getX = e.getX() - pont.x;
                                            int getY = e.getY() - pont.y;

                                            panelCurrent.setLocation(x + getX, y + getY);
                                        }
                                    });

                                    OSMain.os.frameEmu.repaint();
                                    OSMain.os.frameEmu.revalidate();
                                    panelCurrent.repaint();
                                    OSMain.os.frameEmu.add(panelCurrent);
                                }
                            });

                             tS[0] = bootTrap.getAgent258().loadTask(task[0]);

                             System.out.println(tS[0]);
                             taskAddress.add(tS[0]);
                         }
                     });
                     osNavigation.add(item1_description);
                     bar.add(osNavigation);

                     OSMain.os.frameEmu.setJMenuBar(bar);
                     OSMain.os.frameEmu.repaint();
                 } catch (Exception err) {
                     isLoad = false;
                     System.out.println(err.getMessage());
                 }

        return isLoad;
    }
}
