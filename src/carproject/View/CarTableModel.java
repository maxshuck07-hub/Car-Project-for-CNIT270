/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carproject.View;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author aleks
 * 
 * Custom table model that feeds car inventory rows into the JTable.
 * 
 */
public class CarTableModel extends AbstractTableModel{
    // CAR INFO
    private final String[] columnNames = {"ID", "Year", "Name", "Price", "Condition", "Mileage", "Quantity"};
    private List<Object[]> rows = new ArrayList<>();
    
    // Tells the JTable how many rows/columns exist and what data goes in each cell.
    @Override 
    public int getRowCount() { 
        return rows.size(); 
    }
    @Override 
    public int getColumnCount() {
        return columnNames.length; 
    }
    @Override 
    public String getColumnName(int column) {
        return columnNames[column]; 
    }
    @Override 
    public Object getValueAt(int rowIndex, int columnIndex) {
        return rows.get(rowIndex)[columnIndex]; 
    }
    
    // Replaces the table's car list with fresh database records and refreshes the UI.
    public void setRows(List<Object[]> newRows) {
        this.rows = (newRows != null) ? newRows : new ArrayList<>(); 
        fireTableDataChanged(); 
    }
}
