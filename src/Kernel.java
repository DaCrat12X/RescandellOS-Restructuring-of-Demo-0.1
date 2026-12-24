import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.util.Map;

public class Kernel {
    //automatic load
    MEM128 mem = bootTrap.getMemory();
    static BIOS bios;
    public static Drivers driverManager = new Drivers();
    public static Robot keyManipulate;
    public static final FileSystem system = FileSystems.getDefault();

    //Load drivers and test msg about started kernel
   public void INIT_() {
        try {
            keyManipulate = new Robot();

            System.out.println("Update bootloader...");
            OSMain.consoleText.append("Update bootloader...\n");

            System.out.println("Load the test key...");
            OSMain.consoleText.append("Load the test key...\n");
            bootTrap.keyGive("1234567890123456");

            System.out.println("The test Key was load");
            OSMain.consoleText.append("The test Key was load\n");

            System.out.println("Kernel are loaded...");
            OSMain.consoleText.append("Kernel are loaded...\n");
            driverManager.key();

            System.out.println("Drivers were connect!");
            OSMain.consoleText.append("Drivers were connect!\n");

            System.out.println("Start BIOS");
            OSMain.consoleText.append("Start BIOS\n");
            bios = new BIOS();

            System.out.println("Object bios connect");
            OSMain.consoleText.append("Object bios connect\n");

            System.out.println("#1 Test audio...");
            OSMain.consoleText.append("#1 Test audio...\n");

            System.out.println(Kernel.driverManager.music(new File(Kernel.system.getPath("src", "music", "testSound.wav").toString()).getAbsoluteFile(), null,false));
            OSMain.consoleText.append(Kernel.driverManager.music(new File(Kernel.system.getPath("src", "music", "testSound.wav").toString()).getAbsoluteFile(), null,false) + "\n");

            System.err.println("Warning:Interface was hide,after off the OS interface was show!");
            OSMain.consoleText.append("Warning:Interface was hide,after off the OS interface was show!\n");

              Runtime.getRuntime().exec("taskkill /f /im explorer.exe");

            Thread.sleep(1500);

            System.out.println("#2 Test connect to audio...");
            OSMain.consoleText.append("#2 Test connect to audio...\n");

            System.out.println(Kernel.driverManager.music(null, new URL("https://raw.githubusercontent.com/Guest666Hi/ServerSwordOS/main/testSound.wav"),true));
            OSMain.consoleText.append(Kernel.driverManager.music(null, new URL("https://raw.githubusercontent.com/Guest666Hi/ServerSwordOS/main/testSound.wav"),true) + "\n");

            Thread.sleep(1500);

            System.out.println("Kernel is ready to start!");
            OSMain.consoleText.append("Kernel is ready to start!\n");

            System.out.println("███████╗███████╗██████╗ ██████╗  ██████╗ ███╗   ██╗\n" +
                    "╚══███╔╝██╔════╝██╔══██╗██╔══██╗██╔═══██╗████╗  ██║\n" +
                    "  ███╔╝ █████╗  ██████╔╝██████╔╝██║   ██║██╔██╗ ██║\n" +
                    " ███╔╝  ██╔══╝  ██╔══██╗██╔══██╗██║   ██║██║╚██╗██║\n" +
                    "███████╗███████╗██║  ██║██║  ██║╚██████╔╝██║ ╚████║\n" +
                    "╚══════╝╚══════╝╚═╝  ╚═╝╚═╝  ╚═╝ ╚═════╝ ╚═╝  ╚═══╝\n" +
                    "\n" +
                    "              >>> Kernel started.\nOSMain is reading <<<");

            OSMain.consoleText.append("███████╗███████╗██████╗ ██████╗  ██████╗ ███╗   ██╗\n" +
                    "╚══███╔╝██╔════╝██╔══██╗██╔══██╗██╔═══██╗████╗  ██║\n" +
                    "  ███╔╝ █████╗  ██████╔╝██████╔╝██║   ██║██╔██╗ ██║\n" +
                    " ███╔╝  ██╔══╝  ██╔══██╗██╔══██╗██║   ██║██║╚██╗██║\n" +
                    "███████╗███████╗██║  ██║██║  ██║╚██████╔╝██║ ╚████║\n" +
                    "╚══════╝╚══════╝╚═╝  ╚═╝╚═╝  ╚═╝ ╚═════╝ ╚═╝  ╚═══╝\n" +
                    "\n" +
                    "              >>> Kernel started.\nOSMain is reading <<<");
        } catch (Exception err) {
            System.out.println("FAILED BY KERNEL:\n"+err.getMessage());
        }
    }

    //Clear
    public void clearing(Types type){
        System.gc();

           for (Map.Entry<String,Object> currentMEM : MEM128.sector.get(type).entrySet()) {
               System.out.println("old:"+currentMEM.getValue());
               if (currentMEM.getValue() == null) {
                   MEM128.sector.get(type).remove(currentMEM.getKey(),currentMEM.getValue());
                   System.out.println("Delete!");
               }
           }
    }
}
