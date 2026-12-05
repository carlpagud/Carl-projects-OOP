
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Supply extends JFrame {

    private JPanel MainPanel;
    private JComboBox cbitem;
    private JButton btnadd;
    private JButton btnremove;
    private JLabel lbl;
    private JList jlist;


    private double total = 0.00;

    private DefaultListModel<String> model = new DefaultListModel<>();
    private ArrayList<Double> prices = new ArrayList<>();

    private String[] items = {"Notebook", "Ballpen", "Pencil", "Eraser", "Folder"};
    private final double[] itemPrices = {35, 15, 10, 8, 20};

    public Supply() {

        setContentPane(MainPanel);

        cbitem.removeAllItems();
        for (int i = 0; i < items.length; i++) {
            cbitem.addItem(items[i] + " - " + itemPrices[i]);
        }

        jlist.setModel(model);
        lbl.setText("Total: 0.00");

        // ADD BUTTON
        btnadd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int index = cbitem.getSelectedIndex();
                double price = itemPrices[index];

                model.addElement(items[index] + " - " + String.format("%.2f", price));

                prices.add(price);
                total += price;

                lbl.setText("Total: " + String.format("%.2f", total));
            }
        });

        // REMOVE BUTTON
        btnremove.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int selectedIndex = jlist.getSelectedIndex();

                if (selectedIndex != -1) {

                    total -= prices.get(selectedIndex);

                    model.remove(selectedIndex);
                    prices.remove(selectedIndex);

                    lbl.setText("Total: " + String.format("%.2f", total));
                } else {
                    JOptionPane.showMessageDialog(null, "Select an item to remove");
                }
            }
        });
    }
}

