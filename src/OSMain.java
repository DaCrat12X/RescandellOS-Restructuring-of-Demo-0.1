import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.geom.RoundRectangle2D;
import java.io.File;

public class OSMain {
    public static EMU_START emulator = new EMU_START();
    public static JTextArea consoleText = new JTextArea("...");
   // boolean isEMU
    static {
        emulator.SHELL_();
    }

        public static File passwordFile;
    public static final File[] currentReadFile = new File(Kernel.system.getPath("src", "Agent613").toString()).getAbsoluteFile().listFiles();
   static Kernel kernelOS;
   static Thread th; //fast task
    static boolean isBIOSStart = false;
   static GuiOS os = new GuiOS();

    public static void OsStart(){
        try {
            //gui start
            Kernel.driverManager.music(new File(Kernel.system.getPath("src", "music", "logoSound.wav").toString()).getAbsoluteFile(), null, false);

            JFrame frameLogo = new JFrame("Logo of Rescandell");
            frameLogo.setUndecorated(true);
            frameLogo.setResizable(false);
            frameLogo.setBounds(600, 350, 320, 182);
            frameLogo.setContentPane(new JLabel(new ImageIcon(String.valueOf(new File(Kernel.system.getPath("src", "Materials", "logo.gif").toString()).getAbsoluteFile()))));
            frameLogo.setVisible(true);
            frameLogo.setAlwaysOnTop(true);

            isBIOSStart = true;

            th = Thread.startVirtualThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        //Shape
                        os.window.setBackground(new Color(0, 0, 0, 0));

                        os.window.setShape(new RoundRectangle2D.Double(
                                0, 0,
                                os.window.getWidth(), os.window.getHeight(), 80, 80
                        ));

                        Thread.sleep(9300);
                       frameLogo.setVisible(false);
                        th = null;
                        isBIOSStart = false;
                        System.gc();

                        //Visible frame
                        os.window.setVisible(true);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        } catch (Exception err) {
            System.out.println(err.getMessage());
        }
    }

    public static int keySave;

    private static void keyCatch(){
        bootTrap.getAgent258().loadTask(Thread.startVirtualThread(new Runnable() {
            @Override
            public void run() {
                while (true) {
                    try {
                        Thread.sleep(20);
                      if (keySave == KeyEvent.VK_B) {
                          if (isBIOSStart) {
                              System.out.println("BIOS opening");
                              Kernel.bios.start();
                              isBIOSStart = false;
                          }
                      }
                        keySave = -1;
                    } catch (Exception err) {
                        System.out.println(err.getMessage());
                    }
                    }
            }
        }));
    }

    public static void main(String[] args) {
        if (currentReadFile.length > 0) {
            passwordFile = currentReadFile[0];
        }

        System.out.println("UI Load library");
        try {
            UIManager.createLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            System.out.println("Library is load!");
        } catch (UnsupportedLookAndFeelException e) {
            System.out.println(e.getMessage());
        }

        consoleText.setForeground(Color.BLUE);
        consoleText.setBackground(new Color(44,43,54,0));
        consoleText.setFont(new Font("Monospaced",Font.BOLD,23));
        consoleText.setVisible(true);
        consoleText.setEnabled(false);
        consoleText.setBounds(0,0,1920,1100);

       EMU_START.shell_frame.add(consoleText);

        EMU_START.shell_frame.setResizable(false);
        EMU_START.shell_frame.setUndecorated(true);
        EMU_START.shell_frame.setVisible(true);

       kernelOS = new Kernel();
        kernelOS.INIT_();
        System.out.println("Loading memory");

        bootTrap.initMEM(kernelOS.mem);

        MEM128.aes.init("1234567890123456");

        //testing os memory
        System.out.println("Testing memory");
        System.out.println(kernelOS.mem.LOAD_(Types.Wave,"OSTestDeleteIsCan"));

        System.out.println("Em SX612 is loading...");

        System.out.println("Final:Load GuiOS");
        os.register(passwordFile != null);

        System.out.println("GuiOS was install!");
        consoleText.setVisible(false);

       // Thread.sleep(6000);
       OsStart();
       keyCatch();
    }
}
