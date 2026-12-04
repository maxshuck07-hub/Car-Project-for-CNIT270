/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carproject.Controller;
import carproject.Model.CarMaker;
import carproject.Model.CarReposotory;
import carproject.View.CarInfoDisplay;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author maxsh
 */
public class CarController {
    private final CarInfoDisplay view;
    private final CarReposotory repository;
    private Integer selectedCarId = null;
    
    public CarController(CarInfoDisplay view, CarReposotory repository) {
        this.view = view;
        this.repository = repository;

        view.addCreateListener(e -> handleCreate());
        view.addUpdateListener(e -> handleUpdate());
        view.addDeleteListener(e -> handleDeleteOrCheckout());
        view.addClearListener(e -> handleClear());
        view.addTableSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                handleRowSelection();
            }
        });
        
        refreshTable();
    }
    
    //Loads all cars from the repository and refreshes the JTable in the view.
    private void refreshTable() {
        List<CarMaker> cars = repository.findAll();
        List<Object[]> tableRows = new ArrayList<>();

        for (CarMaker car : cars) {
            tableRows.add(new Object[]{
                car.getId(),
                car.getYear(),
                car.getName(),
                car.getPrice(),
                car.getCondition(),
                car.getMileage(),
                car.getQuantity()
            });
        }

        view.updateTableRows(tableRows);
    }
    
    //Reads and validates form inputs
    private CarMaker buildCarFromInput(int id) {
        String yearStr = view.getYearText();
        String name = view.getCarNameText();
        String priceStr = view.getPriceText();
        String condition = view.getConditionSelected();
        String mileageStr = view.getMileageText();
        String qtyStr = view.getQuantityText();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Please enter a name of car.", "Missing Input", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        try {
            int year = Integer.parseInt(yearStr);
            double price = Double.parseDouble(priceStr);
            int mileage = Integer.parseInt(mileageStr);
            int quantity = Integer.parseInt(qtyStr);

            if (year < 1886 || year > 2100) {
                JOptionPane.showMessageDialog(view, "Please enter a valid vehicle year.", "Invalid Year", JOptionPane.WARNING_MESSAGE);
                return null;
            }
            if (price < 0 || mileage < 0 || quantity < 0) {
                JOptionPane.showMessageDialog(view, "Price, mileage, and quantity cannot be negative.", "Invalid Number", JOptionPane.WARNING_MESSAGE);
                return null;
            }

            return new CarMaker(id, year, name, price, condition, mileage, quantity);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Year, Mileage, and Quantity must be whole numbers, and Price must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    //Tracks the selected car ID when a table row is clicked.
    private void handleRowSelection() {
        int row = view.getSelectedRowIndex();
        if (row < 0) {
            return;
        }

        Object idObj = view.getValueAtRow(row, 0);
        if (idObj == null) {
            return;
        }

        selectedCarId = Integer.parseInt(idObj.toString());
        view.setFormFields(
            view.getValueAtRow(row, 1).toString(),
            view.getValueAtRow(row, 2).toString(),
            view.getValueAtRow(row, 3).toString(),
            view.getValueAtRow(row, 4).toString(),
            view.getValueAtRow(row, 5).toString(),
            view.getValueAtRow(row, 6).toString()
        );
    }
    
    //Saves a new car to the repository
    private void handleCreate() {
        CarMaker newCar = buildCarFromInput(0);
        if (newCar == null) {
            return;
        }

        repository.save(newCar);
        refreshTable();
        view.setStatusMessage(newCar.getName() + " has been added to the parking lot");
        handleClear();
    }
    
    //Updates an existing selected car record in the database
    private void handleUpdate() {
        if (selectedCarId == null) {
            JOptionPane.showMessageDialog(view, "Please select a car from the table before updating.", "No Car Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        CarMaker updatedCar = buildCarFromInput(selectedCarId);
        if (updatedCar == null) {
            return;
        }

        repository.save(updatedCar);
        refreshTable();
        view.setStatusMessage("Updated " + updatedCar.getName() + " (Qty: " + updatedCar.getQuantity() + ")");
        handleClear();
    }
    
    //Updates or deletes the record in the repository, and refreshes the table.
    private void handleDeleteOrCheckout() {
        if (selectedCarId == null) {
            JOptionPane.showMessageDialog(view, "Please select a car from the table before deleting or checking out.", "No Car Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        CarMaker car = repository.findById(selectedCarId);
        if (car == null) {
            JOptionPane.showMessageDialog(view, "Selected car could not be found in the database.", "Not Found", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String input = JOptionPane.showInputDialog(view, "How many '" + car.getName() + "' units are being checked out/removed? (Current Qty: " + car.getQuantity() + ")", "Checkout / Delete Car", JOptionPane.PLAIN_MESSAGE);

        if (input == null) {
            return;
        }

        try {
            int removeCount = Integer.parseInt(input.trim());
            if (removeCount <= 0 || removeCount > car.getQuantity()) {
                JOptionPane.showMessageDialog(view, "Enter a number between 1 and " + car.getQuantity() + ".", "Invalid Quantity", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int remaining = car.getQuantity() - removeCount;
            if (remaining == 0) {
                repository.deleteById(car.getId());
                view.setStatusMessage("Checked out last " + car.getName() + " — removed from lot");
            } else {
                car.setQuantity(remaining);
                repository.save(car);
                view.setStatusMessage("Checked out " + removeCount + "x " + car.getName() + " (" + remaining + " left)");
            }

            refreshTable();
            handleClear();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Please enter a valid whole number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //Clears the active car selection
    private void handleClear() {
        selectedCarId = null;
        view.clearFields();
    }
}
