import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class New extends JFrame{
    private JPanel MainPanel;
    private JTextField txtname;
    private JTextField txtcourse;
    private JComboBox cbitems;
    private JList list1;
    private JButton btnAdd;
    private JButton btnDelete;
    private JLabel lbl;

    private DefaultListModel<String> model = new DefaultListModel<>();
    private ArrayList<Double> itemlist = new ArrayList<>();

    private String[] itemName = {"Book", "Pen", "Laptop"};
    private double[] itemPrice = {12.00, 8.00, 190.00};
    private double total = 0.00;

    public New() {
        setContentPane(MainPanel);

        cbitems.removeAllItems();
        for (int i = 0; i < itemName.length; i++) {
            cbitems.addItem(itemName[i] + "-" + itemPrice[i]);
        }

        list1.setModel(model);
        lbl.setText("Total: 0.00");

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int index = cbitems.getSelectedIndex();
                double price = itemPrice[index];

                model.addElement("[Name: " + txtname.getText() + ", Course: " + txtcourse.getitemName[index] + String.format("Total: " + price));
                itemlist.add(price);
                total += price;

                lbl.setText("Total: " + String.format("" + total));
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selected = cbitems.getSelectedIndex();

                if (selected != -1) {
                    total -= itemlist.get(selected);
                    model.remove(selected);
                    itemlist.remove(selected);

                    lbl.setText("Total: " + String.format("" + total));
                }
            }
        });
    }
}
