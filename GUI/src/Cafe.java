import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Cafe extends JFrame {
    private JPanel MainPanel;
    private JComboBox cbItems;
    private JRadioButton rbSizeReg;
    private JRadioButton rbSizeLarge;
    private JCheckBox boxExtra;
    private JCheckBox boxWipped;
    private JButton btnAdd;
    private JButton btnRemove;
    private JList orderList;
    private JTextField txName;
    private JTextArea totalTextArea;
    private JButton checkoutButton;
    private JButton clearButton;

    private double total = 0.00;

    private DefaultListModel<String> model = new DefaultListModel<>();
    private ArrayList<Double> prices  = new ArrayList<>();

    private String[] items = {"Americano", "Cafe Latte", "Matcha Latte", "Iced Latte", "Croissant"};
    private final double[] itemprices = {90.00, 120.00, 130.00, 80.00, 75.00};

    public Cafe() {
        setContentPane(MainPanel);

        cbItems.removeAllItems();
        for (int i = 0; i < items.length; i++) {
            cbItems.addItem(items[i] + "-" + itemprices[i]);
        }

        orderList.setModel(model);
        totalTextArea.setText("0.00");

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int index = cbItems.getSelectedIndex();
                double price = itemprices[index];

                String size = "Regular";
                if (rbSizeLarge.isSelected()) {
                    size = "Large";
                    price += 25;
                }

                String Addons = "";
                if (boxExtra.isSelected()) {
                    price += 20;
                    Addons += ", Extra Shot";
                }

                if (boxWipped.isSelected()) {
                    price +=15;
                    Addons += ", Whipped Cream";
                }

                model.addElement(items[index] + " (" + size + Addons + ") - " + String.format("%.2f", price));

                prices.add(price);
                total += price;

                totalTextArea.setText(String.format("%.2f", total));
            }
        });


        btnRemove.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = orderList.getSelectedIndex();

                if (selectedIndex != -1) {
                    total -= prices.get(selectedIndex);
                    model.remove(selectedIndex);
                    prices.remove(selectedIndex);

                    totalTextArea.setText(String.format("%.2f", total));
                } else {
                    JOptionPane.showMessageDialog(null, "Select an Item to remove");
                }
            }
        });
    }
}
