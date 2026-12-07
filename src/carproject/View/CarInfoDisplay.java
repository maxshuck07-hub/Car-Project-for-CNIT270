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
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.ImageIcon;

/**
 *
 * @author aleks
 * 
 * Main Swing GUI window displaying car input controls on the left and the parking lot inventory table on the right.
 * 
 */
public class CarInfoDisplay extends JFrame{
    // DEFINING IMAGE
    ImageIcon picture = new ImageIcon("istockphoto-824599290-612x612.jpg");

    // INPUT FIELDS (LEFT SIDE)
    private final JTextField txtYear = new JTextField(15);
    private final JTextField txtName = new JTextField(15);
    private final JTextField txtPrice = new JTextField(15);
    private final JComboBox<String> cmbCondition = new JComboBox<>(new String[]{"New", "Used", "Damaged"});
    private final JTextField txtMileage = new JTextField(15);
    private final JTextField txtQuantity = new JTextField(15);
    
    // adding the image to the display
    JLabel lemonPic = new JLabel(picture);
 
    // STATUS MESSAGE BOX
    private final JTextField txtStatus = new JTextField(20);

    // CRUD ACTION BUTTONS
    private final JButton btnCreate = new JButton("Create");
    private final JButton btnUpdate = new JButton("Update");
    private final JButton btnDelete = new JButton("Delete / Checkout");
    private final JButton btnClear = new JButton("Clear");

    // DATABASE TABLE (RIGHT SIDE)
    private final CarTableModel tableModel = new CarTableModel();
    private final JTable carTable = new JTable(tableModel);
    
    public CarInfoDisplay() {
        setTitle("Lemon Dealership *CERTIFIED LEMONS*");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // LEFT PANEL: Holds input rows, status box, and buttons
        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Grid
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

        txtStatus.setEditable(false); // Read-only
        formPanel.add(new JLabel("Status Message:"));
        formPanel.add(txtStatus);
        
        // BUTTON PANEL: Bottom left side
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
        
        // APPLYING LEMON COLORS
        leftPanel.setOpaque(true);
        leftPanel.setBackground(PANEL_BG);
        formPanel.setOpaque(true);
        formPanel.setBackground(PANEL_BG);
        buttonPanel.setOpaque(true);
        buttonPanel.setBackground(PANEL_BG);

        // STYLE STATUS BOX AND BUTTONS
        txtStatus.setBackground(new Color(255, 253, 230));
        txtStatus.setForeground(TEXT_DARK);

        JButton[] buttons = {btnCreate, btnUpdate, btnDelete, btnClear};
        for (JButton btn : buttons) {
            btn.setBackground(ACCENT_GOLD);
            btn.setForeground(TEXT_DARK);
            btn.setContentAreaFilled(false);
            btn.setOpaque(true);
        }

        // STYLE TABLE HEADER AND GIVE TABLE ROOM ON THE RIGHT
        carTable.getTableHeader().setBackground(TABLE_HEADER_BG);
        carTable.getTableHeader().setForeground(Color.WHITE);
        carTable.setRowHeight(24);
        tableScrollPane.setPreferredSize(new Dimension(520, 320));
    }
    
    // GETTERS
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

    //Returns the row
    public int getSelectedRowIndex() { 
        return carTable.getSelectedRow(); 
    }

    //Updates the text in status message
    public void setStatusMessage(String message) { 
        txtStatus.setText(message); 
    }

    //Updates the table
    public void updateTableRows(List<Object[]> rows) {
        tableModel.setRows(rows); 
    }
    
    //Resets all input fields
    public void clearFields() {
        txtYear.setText("");
        txtName.setText("");
        txtPrice.setText("");
        cmbCondition.setSelectedIndex(0);
        txtMileage.setText("");
        txtQuantity.setText("");
        carTable.clearSelection();
    }

    //ACTION LISTENERS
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
    
    //ACTION LISTNER FOR TABLE
    public void addTableSelectionListener(javax.swing.event.ListSelectionListener listener) {
        carTable.getSelectionModel().addListSelectionListener(listener);
    }

    //Returns the value at the given row and column index
    public Object getValueAtRow(int row, int column) {
        return tableModel.getValueAt(row, column);
    }

    //Populates the input fields
    public void setFormFields(String year, String name, String price, String condition, String mileage, String quantity) {
        txtYear.setText(year);
        txtName.setText(name);
        txtPrice.setText(price);
        cmbCondition.setSelectedItem(condition);
        txtMileage.setText(mileage);
        txtQuantity.setText(quantity);
    }
    
    // LEMON DEALERSHIP COLOR PALETTE
    private static final Color PANEL_BG = new Color(255, 248, 196);      // Soft lemon background
    private static final Color ACCENT_GOLD = new Color(245, 200, 35);   // Rich lemon/gold highlight
    private static final Color TEXT_DARK = new Color(35, 35, 35);       // Dark charcoal text
    private static final Color TABLE_HEADER_BG = new Color(45, 42, 30); // Dark header to match coffee example
}
