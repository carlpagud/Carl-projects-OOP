import javax.swing.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Form extends JFrame {
    private JPanel MainPanel;
    private JList list1;
    private JTable table1;
    private JSlider slider1;
    private JCheckBox checkBox1;
    private JCheckBox checkBox2;
    private JCheckBox checkBox3;
    private JCheckBox checkBox4;
    private JCheckBox checkBox5;
    private JRadioButton radioButton1;
    private JRadioButton radioButton2;

    public Form(){
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(MainPanel);
        pack();
        setVisible(true);


        slider1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                super.mouseDragged(e);
                if (slider1.getY() < 50) {
                    JOptionPane.showConfirmDialog(Form.this, "YOU ARE NOT IN THAT LEVEL");

                }else {
                    JOptionPane.showMessageDialog(null, "YOU ARE IN THAT LEVEL");
                }
            }
        });
        slider1.addComponentListener(new ComponentAdapter() {
        });
    }
}
