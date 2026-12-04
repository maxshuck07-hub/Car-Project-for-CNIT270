/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carproject.Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author maxsh
 */
public class DBConnectionFactory {
    //Tells java to look for a cars.db file for the database for the cars and if it does not find it then it makes a blank one
    private static final String URL = "jdbc:sqlite:cars.db";
    
    //When CarRepoList needs to run a SQL command then it passes it over to this method to connect it to the database
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL);
    }
}
