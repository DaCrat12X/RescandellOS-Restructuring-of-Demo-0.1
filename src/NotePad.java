import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NotePad {
   public JTextArea area;

    public NotePad(JPanel appCurent){
        JMenuBar bar = new JMenuBar();
        bar.setBounds(0,0,appCurent.getWidth(),25);
        appCurent.add(bar);

        JMenu menu = new JMenu("NotePad");
        JMenuItem item1 = new JMenuItem("Save");
        JMenuItem item2 = new JMenuItem("Read");

        menu.add(item1);
        menu.add(item2);

        bar.add(menu);

        item1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, bootTrap.getAgent613().create(area.getText(),Types.Field));
            }
        });

        item2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = bootTrap.getAgent613().read(JOptionPane.showInputDialog(null,"Enter Address:"));
                area.setText(text);
               JOptionPane.showMessageDialog(null, text);
            }
        });

         area = new JTextArea("Hello RescandellOS NotePad!");
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFocusable(true);
        area.setBounds(0,25,appCurent.getWidth(),appCurent.getHeight());

        JScrollPane barScroll = new JScrollPane(area);
        barScroll.setBounds(0,25,appCurent.getWidth(),appCurent.getHeight());

        appCurent.add(barScroll);
        appCurent.add(bar);
    }
}
