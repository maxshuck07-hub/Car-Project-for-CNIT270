/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carproject.View;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 *
 * @author aleks
 * 
 * Main Swing GUI window displaying car input controls on the left and the parking lot inventory table on the right.
 * 
 */
public class CarInfoDisplay extends JFrame{
    // INPUT FIELDS (LEFT SIDE)
    private final JTextField txtYear = new JTextField(15);
    private final JTextField txtName = new JTextField(15);
    private final JTextField txtPrice = new JTextField(15);
    private final JComboBox<String> cmbCondition = new JComboBox<>(new String[]{"New", "Used", "Damaged"});
    private final JTextField txtMileage = new JTextField(15);
    private final JTextField txtQuantity = new JTextField(15);

    // STATUS MESSAGE BOX ("Name of car has been added to the parking lot")
    private final JTextField txtStatus = new JTextField(20);

    // CRUD ACTION BUTTONS
    private final JButton btnCreate = new JButton("Create");
    private final JButton btnUpdate = new JButton("Update");
    private final JButton btnDelete = new JButton("Delete / Checkout");
    private final JButton btnClear = new JButton("Clear");

    // DATABASE TABLE (RIGHT SIDE)
    private final CarTableModel tableModel = new CarTableModel();
    private final JTable carTable = new JTable(tableModel);
    
    //Sets up the JFrame layout, input form, buttons, and inventory table.
    public CarInfoDisplay() {
        setTitle("Lemon Dealership *CERTIFIED LEMONS*");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // LEFT PANEL: Holds input rows, status box, and buttons
        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Grid of 7 rows (6 car fields + 1 status message field), 2 columns (Label + Input)
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 8, 8));
        formPanel.add(new JLabel("Year:"));
        formPanel.add(txtYear);
        formPanel.add(new JLabel("Name of Car:"));
        formPanel.add(txtName);
        formPanel.add(new JLabel("Price:"));
        formPanel.add(txtPrice);
        formPanel.add(new JLabel("Condition:"));
        formPanel.add(cmbCondition);
        formPanel.add(new JLabel("Mileage:"));
        formPanel.add(txtMileage);
        formPanel.add(new JLabel("Quantity:"));
        formPanel.add(txtQuantity);

        txtStatus.setEditable(false); // Read-only status readout
        formPanel.add(new JLabel("Status Message:"));
        formPanel.add(txtStatus);

        // BUTTON PANEL: Bottom of the left side
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        buttonPanel.add(btnCreate);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        leftPanel.add(formPanel, BorderLayout.CENTER);
        leftPanel.add(buttonPanel, BorderLayout.SOUTH);

        // RIGHT PANEL: Scrollable JTable showing the database
        JScrollPane tableScrollPane = new JScrollPane(carTable);
        tableScrollPane.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));

        add(leftPanel, BorderLayout.WEST);
        add(tableScrollPane, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null); // Centers window on screen
    }
    
    // GETTERS FOR CONTROLLER TO READ USER INPUTS
    public String getYearText() { 
        return txtYear.getText().trim(); 
    }
    public String getCarNameText() { 
        return txtName.getText().trim(); 
    }
    public String getPriceText() { 
        return txtPrice.getText().trim(); 
    }
    public String getConditionSelected() { 
        return (String) cmbCondition.getSelectedItem(); 
    }
    public String getMileageText() { 
        return txtMileage.getText().trim(); 
    }
    public String getQuantityText() { 
        return txtQuantity.getText().trim(); 
    }

    //Returns the currently selected row index in the JTable (-1 if none selected).
    public int getSelectedRowIndex() { 
        return carTable.getSelectedRow(); 
    }

    //Updates the read-only status text field on the left panel.
    public void setStatusMessage(String message) { 
        txtStatus.setText(message); 
    }

    //Refreshes the JTable with updated rows from the database.
    public void updateTableRows(List<Object[]> rows) {
        tableModel.setRows(rows); 
    }

    /** Resets all input fields back to blank/default. */
    public void clearFields() {
        txtYear.setText("");
        txtName.setText("");
        txtPrice.setText("");
        cmbCondition.setSelectedIndex(0);
        txtMileage.setText("");
        txtQuantity.setText("");
        carTable.clearSelection();
    }

    // LISTENER HOOKS SO CONTROLLER CAN HANDLE BUTTON CLICKS
    public void addCreateListener(ActionListener listener) {
        btnCreate.addActionListener(listener); 
    }
    public void addUpdateListener(ActionListener listener) { 
        btnUpdate.addActionListener(listener); 
    }
    public void addDeleteListener(ActionListener listener) { 
        btnDelete.addActionListener(listener); 
    }
    public void addClearListener(ActionListener listener) { 
        btnClear.addActionListener(listener); 
    }
}
