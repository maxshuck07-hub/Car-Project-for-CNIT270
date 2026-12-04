/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package carproject;
import carproject.View.CarInfoDisplay;
import javax.swing.SwingUtilities;

/**
 *
 * @author maxsh
 */
public class CarProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //Testing View
        SwingUtilities.invokeLater(() -> {
            CarInfoDisplay view = new CarInfoDisplay();
            view.setVisible(true);
        });
    }
    
}
