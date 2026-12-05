import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Library extends JFrame {

    private JPanel MainPanel;
    private JTextField txBookName;
    private JTextField txAuthor;
    private JComboBox cbChoice;
    private JButton btnAdd;
    private JList BookList;
    private JButton btnDelete;

    private DefaultListModel<String> list;

    public Library() {
        setContentPane(MainPanel);

        list = new DefaultListModel<>();
        BookList.setModel(list);


        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String addList = String.format("Title: " + txBookName.getText() +  " | " +"Author: " + txAuthor.getText() +
                        " | " + "Genre: " + cbChoice.getSelectedItem().toString());
                list.addElement(addList);
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIdx = BookList.getSelectedIndex();

                if (selectedIdx != -1) {
                    list.remove(selectedIdx);
                } else {
                    JOptionPane.showMessageDialog(Library.this, "Please select a book to remove");
                }
            }
        });
    }
}
