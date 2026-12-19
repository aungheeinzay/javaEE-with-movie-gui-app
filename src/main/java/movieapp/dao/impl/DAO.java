package movieapp.dao.impl;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author MSI
 */
public class DAO {
    private Connection conn;
    private static DAO singleton;
    private DAO()
    {
        try
        {
            this.conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/movie_db","root","admin");
        }
        catch(SQLException ex){
            System.out.println("Exception "+ex.getMessage());
        }
        
    }
    public static DAO getSingleton()
    {
        if(singleton ==null)
        {
            singleton = new DAO();
        }
        return singleton; 
    }
    public Connection getConnection(){
        return this.conn;
    }
}
