import javax.swing.*;

public class MainLibrary {
    void main () {
        JFrame frame = new Library();
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setTitle("Library Book Management System");
        frame.setVisible(true);
        frame.setSize(500,500);
    }
}
