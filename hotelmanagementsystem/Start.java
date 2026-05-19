package hotelmanagementsystem;

import hotelmanagementsystem.gui.CustomerGUI;
import javax.swing.SwingUtilities;



public class Start {

       public static void main(String[] args) {

        SwingUtilities.invokeLater(CustomerGUI::new);
    }
}