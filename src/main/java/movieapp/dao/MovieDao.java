/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.dao;

import java.util.ArrayList;
import movieapp.dao.model.Movie;

/**
 *
 * @author MSI
 */
public interface MovieDao {
    ArrayList<Movie> getAllMovie();
    void addMovie(Movie moive);
    void deleteMovieById(int id);
    void updateMovie(Movie movie); 
}
