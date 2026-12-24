import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BIOS {
    JFrame frame = new JFrame("BIOS");

    public BIOS(){
        System.out.println("██████╗ ██╗ ██████╗ ███████╗\n" +
                "██╔══██╗██║██╔═══██╗██╔════╝\n" +
                "██████╔╝██║██║   ██║███████╗\n" +
                "██╔══██╗██║██║   ██║╚════██║\n" +
                "██████╔╝██║╚██████╔╝███████║\n" +
                "╚═════╝ ╚═╝ ╚═════╝ ╚══════╝");

        System.out.println("BIOS is work.");

        frame.getContentPane().setBackground(Color.BLUE);
        frame.setLayout(null);
        frame.setUndecorated(true);
        frame.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        frame.setResizable(false);
        frame.setBounds(650,200,800,500);
    }

    public void start(){
        frame.setVisible(true);

        JLabel labelBIOS = new JLabel("BIOS");
        labelBIOS.setForeground(new Color(255, 13, 13));
        labelBIOS.setSize(600,50);
        labelBIOS.setLocation(400,0);
        labelBIOS.setFont(new Font("Monospaced",Font.BOLD,20));
        frame.add(labelBIOS);

        JComboBox<String> item = new JComboBox<>();
        item.setSize(200,50);
        item.setLocation(350,50);
        item.setToolTipText("MEMs");
        item.setVisible(true);

        for (Map.Entry<Types, ConcurrentHashMap<String,Object>> memSector : MEM128.sector.entrySet()) {
            item.addItem(memSector.getKey() + ":" + memSector.getValue().size());
        }

        frame.add(item);

        JButton button = new JButton("Ok");
        button.setSize(100,50);
        button.setLocation(350,100);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
            }
        });
        frame.add(button);

        frame.repaint();
    }
}
