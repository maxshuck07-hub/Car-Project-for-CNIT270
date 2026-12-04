/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package carproject;
import carproject.Controller.CarController;
import carproject.Model.CarRepoList;
import carproject.Model.CarReposotory;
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
        SwingUtilities.invokeLater(() -> {
            CarReposotory repository = new CarRepoList();
            CarInfoDisplay view = new CarInfoDisplay();
            new CarController(view, repository);
            view.setVisible(true);
        });
    }
    
}
