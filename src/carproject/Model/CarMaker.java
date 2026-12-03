/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carproject.Model;

/**
 *
 * @author maxsh
 */
public class CarMaker {
    private int id;
    private int year;
    private String name;
    private double price;
    private String condition;
    private int mileage;
    private int quantity;
    
    // this construtor has id and its needed when its loading it into the existing rows for SQLite
    public CarMaker(int id, int year, String name, double price, String condition, int mileage, int quantity){
        this.id = id;
        this.year = year;
        this.name = name;
        this.price = price;
        this.condition = condition;
        this.mileage = mileage;
        this.quantity = quantity;
    }
    // constructor where the id is set to 0 for the brand new cars before SQLite assigns them an ID
    public CarMaker(int year, String name, double price, String condition, int mileage, int quantity){
        this.id = 0;
        this.year = year;
        this.name = name;
        this.price = price;
        this.condition = condition;
        this.mileage = mileage;
        this.quantity = quantity;
    }

    //all the getters and setters for all the variables
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    //if it works we should be able to call this if we need to print everything in one line and having our own should make it easier
    @Override
    public String toString(){
        return String.format("[%d] %d %s | $%.2f | %s | %d mi | Qty: %d",
                id, year, name, price, condition, mileage, quantity);
    }
}
