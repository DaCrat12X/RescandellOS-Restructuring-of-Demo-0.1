import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.concurrent.ThreadLocalRandom;

public class GuiOS {
    public JFrame frameEmu = new JFrame("RescandellOS 5.0");
    private Point pont;
    public JFrame window;
    public ImageIcon[] arrIMG = new ImageIcon[5];
    public File[] file = new File(Kernel.system.getPath("src","background").toString()).getAbsoluteFile().listFiles();
    public File[] agent613 = new File(Kernel.system.getPath("src","Agent613").toString()).getAbsoluteFile().listFiles();
    private Font fontCurrent;

    public void register(boolean isLogin) {
        try {
            System.out.println("LOAD:"+OSMain.emulator.EMU_COMPILER());

            fontCurrent = Font.createFont(Font.TRUETYPE_FONT, new File(Kernel.system.getPath("src", "Fonts", "Xbka.ttf").toString()).getAbsoluteFile()).deriveFont(20f);

            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception err) {
            System.out.println(err.getMessage());
        }
        for (int i = 0; i < 4; i++) {
            arrIMG[i] = new ImageIcon(String.valueOf(file[i]));
        }

                ImageIcon background = arrIMG[ThreadLocalRandom.current().nextInt(0,4)];

                window = new JFrame("Register page");
                window.setSize(background.getIconWidth(), background.getIconHeight());
                window.setLocation(0,0);
                window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
                window.setLayout(null);
                window.setResizable(false);
                window.setUndecorated(true);
                window.setVisible(false);
               window.setContentPane(new JLabel(background));
                window.getContentPane().setBackground(new Color(64, 0, 255, 171));
                window.setAlwaysOnTop(true);

                JTextArea areaNick = new JTextArea("Scott");
                areaNick.setFont(fontCurrent);
                areaNick.setBounds((background.getIconWidth() / 2) - 100, 100,300,30);
                window.add(areaNick);

                JTextArea areaPassword = new JTextArea("PASSWORD");
                areaPassword.setFont(fontCurrent);
                areaPassword.setBounds((background.getIconWidth() / 2) - 100, 130,300,30);
                window.add(areaPassword);

                JButton submit = new JButton("Submit");
                submit.setFont(fontCurrent.deriveFont(17f));
                submit.setBounds((background.getIconWidth() / 2) - 100,180,100,35);

                window.add(submit);

                JComboBox<NamesAll> namesJComboBox = new JComboBox<>();
                namesJComboBox.setToolTipText("Preset usernames");
                namesJComboBox.setBackground(new Color(29, 164, 213, 98));
                namesJComboBox.setBounds(background.getIconWidth() - 125,0,100,25);
                window.add(namesJComboBox);

                for (NamesAll all : NamesAll.values()) {
                    namesJComboBox.addItem(all);
                }

                submit.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (!areaNick.getText().isBlank() && !areaPassword.getText().isBlank()) {
                            if (isLogin) {
                                String readFile = bootTrap.getAgent613().read(agent613[agent613.length - 1].getName());
                                String readPassword = readFile.split(":")[1];
                                String readNick = readFile.split(":")[0];

                                if (readNick.equals(areaNick.getText()) && readPassword.equals(areaPassword.getText())) {
                                            JOptionPane.showMessageDialog(null,"Вы успешно вошли!\nПосле нажатия на Ok эмулятор запустится.");
                                    window.dispose();
                                    emuStart();
                                } else {
                                    JOptionPane.showMessageDialog(null,"The password or nick isn't valid!");
                                }
                            } else {
                                String code = areaNick.getText() + ":" + areaPassword.getText();

                                String addressCurrent = bootTrap.getAgent613().create(code,Types.Wave);
                                MEM128.sector.get(Types.Wave).remove(addressCurrent);

                                System.out.println("Password and name is initialize");
                                JOptionPane.showMessageDialog(null,"Вы успешно вошли!\nПосле нажатия на Ok эмулятор запустится.");
                                window.dispose();

                                emuStart();
                            }
                        } else {
                            JOptionPane.showMessageDialog(null,"The password or username isn't correct!");
                        }
                    }
                });

        namesJComboBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                    areaNick.setText(namesJComboBox.getSelectedItem().toString());
            }
        });

                window.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        pont = e.getPoint();
                    }
                });

                window.addMouseMotionListener(new MouseMotionAdapter() {
                    @Override
                    public void mouseDragged(MouseEvent e) {
                        int x = window.getX();
                        int y = window.getY();

                        int getX = e.getX() - pont.x;
                        int getY = e.getY() - pont.y;

                            window.setLocation(x + getX, getY + y);
                    }
                });

                if (isLogin) {
                    namesJComboBox.setVisible(false);
                    areaNick.setText("Nick");
                    areaPassword.setText("Password");
                    submit.setText("Login");
                    window.setTitle("Login page");
                }
            }

            public void emuStart() {
                frameEmu.setVisible(true);
            }
        }