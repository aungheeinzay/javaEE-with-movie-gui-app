/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.dao.impl;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import movieapp.dao.MovieActorDao;
import movieapp.dao.model.Actor;
import movieapp.dao.model.Genre;

/**
 *s
 * @author MSI
 */
public class MovieActorDaoImpl extends BaseDao implements MovieActorDao {

    @Override
    public void addActortoMovie(int movieId, int actorId) {
        String sql = "INSERT INTO movie_actor(movie_id,actor_id) VALUES(?,?);";
        
        try(PreparedStatement stmt = this.con.prepareStatement(sql)){
            stmt.setInt(1, movieId);
            stmt.setInt(2, actorId);
            stmt.executeUpdate();
        }
        catch(SQLException ex){
            ex.printStackTrace();
        }
    } 

    @Override
    public List<Actor> getAllActorForMovie(int movieId) {
        ArrayList<Actor> actors = new ArrayList();
        String sql = """
                     SELECT actor.* FROM movie_actor,actor
                     WHERE movie_actor.actor_id = actor.id
                     AND movie_actor.movie_id =?;
                     """;
            try(PreparedStatement stmt = con.prepareStatement(sql))
        {
            stmt.setInt(1,movieId);
            ResultSet result =stmt.executeQuery();
            while(result.next()){
                int id = result.getInt("id");
                String name =result.getString("name");
                String gender =result.getString("gender");
                Date bod = result.getDate("birthday");
                
                actors.add(new Actor(id,name,gender,bod));
            }
            result.close();
        }
        catch(SQLException ex){
            ex.printStackTrace();
        }
            return actors;
    }
    }
