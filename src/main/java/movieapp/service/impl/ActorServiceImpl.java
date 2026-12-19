/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service.impl;

import java.sql.Date;
import java.util.ArrayList;
import movieapp.dao.ActorDao;
import movieapp.dao.impl.ActorDaoImpl;
import movieapp.dao.model.Actor;
import movieapp.service.ActorService;

/**
 *
 * @author MSI
 */
public class ActorServiceImpl implements ActorService {
    ActorDao dao = new ActorDaoImpl();
   
    @Override
    public ArrayList<Actor> getAllActors() {
        return this.dao.getALlActors();
    }

    @Override
    public void saveActor(String name,String gender,Date dob) {
        this.dao.saveActor(new Actor(0,name,gender,dob));
    }
  
    @Override
    public void deleteActor(int id){
        this.dao.deleteActor(id);
    }
}
