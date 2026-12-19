/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service;

import java.sql.Date;
import java.util.ArrayList;
import movieapp.dao.model.Actor;

/**
 *
 * @author MSI
 */
public interface ActorService {
    ArrayList<Actor> getAllActors();
    public void saveActor(String name,String gender,Date dob);
    public void deleteActor(int id);
}
