/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package carproject.Model;

import java.util.ArrayList;

/**
 *
 * @author maxsh
 */
public interface CarReposotory {
    // Return all cars (from ArrayList cache)
    ArrayList<CarMaker> findAll();

    // Find a single car by ID
    CarMaker findById(int id);

    // Insert a new car or update an existing car
    CarMaker save(CarMaker car);

    // Delete a car by ID
    void deleteById(int id);
}
