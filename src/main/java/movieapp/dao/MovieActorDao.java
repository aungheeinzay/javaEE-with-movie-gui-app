/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.dao;

import java.util.List;
import movieapp.dao.model.Actor;

/**
 *
 * @author MSI
 */
public interface MovieActorDao {
    void addActortoMovie(int movieId,int actorId);
    List<Actor> getAllActorForMovie(int movieId);
}
