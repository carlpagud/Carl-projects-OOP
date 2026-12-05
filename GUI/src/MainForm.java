import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainForm extends JFrame{
    private JPanel MainPanel;
    private JTextField namefield;
    private JTextField emailfield;
    private JRadioButton techrb;
    private JRadioButton ntechrb;
    private JCheckBox cbjava;
    private JCheckBox cbcpp;
    private JCheckBox cbcsh;
    private JCheckBox cbpy;
    private JComboBox combloc;
    private JButton btnsubmit;
    private JList reglist;

    private DefaultListModel<String> reglistmodel;

    MainForm(){
        setContentPane(MainPanel);

        reglistmodel = new DefaultListModel<>();
        reglist.setModel(reglistmodel);


        btnsubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               String seminartype = techrb.isSelected() ? "Technical" : ntechrb.isSelected() ? "Non-Technical" : "None";

               StringBuilder topics = new StringBuilder();
               if (cbjava.isSelected()) topics.append("Java");
               if (cbcpp.isSelected()) topics.append("C++");
               if (cbpy.isSelected()) topics.append("Python");
               if (cbcsh.isSelected()) topics.append("C#");

               String register = String.format("Name: %s, \nEmail: %s, \nSeminar Type: %s, \nTopics: %s, \nLocation: %s",
                       namefield.getText(), emailfield.getText(), seminartype, topics, combloc.getSelectedItem().toString());

               reglistmodel.addElement(register);

               ntechrb.setSelected(false);
               techrb.setSelected(false);
               cbjava.setSelected(false);
               cbcpp.setSelected(false);
               cbcsh.setSelected(false);
               cbpy.setSelected(false);
            }
        });
    }
}




