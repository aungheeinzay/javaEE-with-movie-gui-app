/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.dao.model;

import java.sql.Date;

/**
 *
 * @author MSI
 */
public record Actor(int id,String name,String gender,Date dateOfBirth) {
}
