/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.dao;

import java.util.ArrayList;
import movieapp.dao.model.Actor;

/**
 *
 * @author MSI
 */
public interface ActorDao {
    ArrayList<Actor> getALlActors();
    public void saveActor(Actor actor);
    public void deleteActor(int id);
}
