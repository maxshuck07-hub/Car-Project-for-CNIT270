/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carproject.Model;


import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author maxsh
 */
public class CarRepoList implements CarReposotory{
    private final ArrayList<CarMaker> carList = new ArrayList<>(); //a list of CarMaker objects
    
    //this is the contructor for CarRepoList and it calls the meathods that handle instrcutions 
    public CarRepoList(){
        createTableIfNotExists();
        loadFromDatabase();
    }
    
    //creates the db / table if it doesnt exist and if it doesnt then it makes it
    private void createTableIfNotExists() {
        String sql = """
            CREATE TABLE IF NOT EXISTS cars (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                year INTEGER NOT NULL,
                name TEXT NOT NULL,
                price REAL NOT NULL,
                condition TEXT NOT NULL,
                mileage INTEGER NOT NULL,
                quantity INTEGER NOT NULL
            );
            """;

        //trys to connect to the database with the DB Connection Factory if its already made it skips this step
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    //loads all areas in database
    private void loadFromDatabase(){
        //clears the ArrayList to make sure it doesnt have anything in it yet when you create a repo list
        carList.clear();
        String sql = "SELECT * FROM cars";
        
        //this connects to the DB
        try(Connection conn = DBConnectionFactory.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)){
            
            while (rs.next()) {
                CarMaker car = new CarMaker(
                    rs.getInt("id"),
                    rs.getInt("year"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getString("condition"),
                    rs.getInt("mileage"),
                    rs.getInt("quantity")
                );
                carList.add(car); //adds what it gets from rs to the carList array
            }
        } catch (SQLException e) { //catches any SQL errors then prints the error
            e.printStackTrace();
        }
    }
    
    @Override
    public ArrayList<CarMaker> findAll(){ //returns the copy of the arraylist to what calls it to show the arraylist
        return new ArrayList<>(carList);
    }
    @Override 
    public CarMaker findById(int id){ //iterates through carList to look for the CarMaker object and gets the id to see if it matches with the one called
        for(CarMaker car : carList){
            if(car.getId() == id){
                return car;
            }
        }
        return null;
    }
    
    @Override
    public CarMaker save(CarMaker car) {
        if (car.getId() == 0) {
            // CREATE: Insert a brand-new car
            String sql = "INSERT INTO cars (year, name, price, condition, mileage, quantity) VALUES (?, ?, ?, ?, ?, ?)";
            try (Connection conn = DBConnectionFactory.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                pstmt.setInt(1, car.getYear());
                pstmt.setString(2, car.getName());
                pstmt.setDouble(3, car.getPrice());
                pstmt.setString(4, car.getCondition());
                pstmt.setInt(5, car.getMileage());
                pstmt.setInt(6, car.getQuantity());
                pstmt.executeUpdate();

                try (ResultSet keys = pstmt.getGeneratedKeys()) {
                    if (keys.next()) {
                        car.setId(keys.getInt(1));
                    }
                }
                carList.add(car);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            // UPDATE: Save changes from checkout, restocking, or condition edits
            String sql = "UPDATE cars SET year = ?, name = ?, price = ?, condition = ?, mileage = ?, quantity = ? WHERE id = ?";
            try (Connection conn = DBConnectionFactory.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setInt(1, car.getYear());
                pstmt.setString(2, car.getName());
                pstmt.setDouble(3, car.getPrice());
                pstmt.setString(4, car.getCondition());
                pstmt.setInt(5, car.getMileage());
                pstmt.setInt(6, car.getQuantity());
                pstmt.setInt(7, car.getId());
                pstmt.executeUpdate();

                loadFromDatabase();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return car;
    }
    
    @Override
    public void deleteById(int id){
        String sql = "DELETE FROM cars WHERE id = ?"; //loads the sql query thing
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {//connects to the db then prpares a statement which is sql

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            carList.removeIf(car -> car.getId() == id); //removes the car after getting the ID and seeing if it equals the id that it pulled
        } catch (SQLException e) {
            e.printStackTrace(); //if it fails shoots the error here
        }
    }
}
