/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.dao.impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import movieapp.dao.MovieGenreDAO;

/**
 *
 * @author MSI
 */
public class MovieGenreDaoImpl extends BaseDao implements MovieGenreDAO {

    @Override
    public void saveMovieGenre(int movieId, int GenreId) {
        String sql = "INSERT INTO movie_genre(movie_id,genre_id) VALUES(?,?);";
        
        try(PreparedStatement stmt = this.con.prepareStatement(sql)){
            stmt.setInt(1, movieId);
            stmt.setInt(2, GenreId);
            stmt.executeUpdate();
        }
        catch(SQLException ex){
            ex.printStackTrace();
        }
    }
    
}
