/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.dao.impl;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import movieapp.dao.ActorDao;
import movieapp.dao.model.Actor;

/**
 *
 * @author MSI
 */
public class ActorDaoImpl extends BaseDao implements ActorDao{

    @Override
    public ArrayList<Actor> getALlActors() {
        ArrayList<Actor> actors = new ArrayList();
        String sql ="SELECT * FROM  actor";
        try(Statement statement = con.createStatement())
        {
            ResultSet result = statement.executeQuery(sql);
            while(result.next())
            {
                int id = result.getInt("id");
                String name =result.getString("name");
                String gender =result.getString("gender");
                Date dob = result.getDate("birthday");
                
                actors.add(new Actor(id,name,gender,dob));
            }
            result.close();
        }
        catch(SQLException ex)
        {
            ex.printStackTrace();
        }
        return actors;
    }

    @Override
    public void saveActor(Actor actor) {
          String sql = "INSERT INTO actor(name,gender,birthday) VALUES(?,?,?)";

       try (PreparedStatement stmt = con.prepareStatement(sql)) {

           stmt.setString(1,actor.name());
           stmt.setString(2,actor.gender());
           stmt.setDate(3, new java.sql.Date(actor.dateOfBirth().getTime()));
           stmt.executeUpdate();
       } catch (SQLException ex) {
          ex.printStackTrace();
        }
  }
  @Override
  public void deleteActor(int id){
      super.deleteById("actor", id);
  }
}
