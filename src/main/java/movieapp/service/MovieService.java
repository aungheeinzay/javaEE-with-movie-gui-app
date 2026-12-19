/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service;

import java.util.ArrayList;
import java.util.List;
import movieapp.dao.model.Actor;
import movieapp.dao.model.Movie;

/**
 *
 * @author MSI
 */
public interface MovieService {
    ArrayList<Movie> getAllMovie();
    void addMovie(String name,int year);
    void deleteMovieById(int id);
    void updateMovie(Movie movie); 
    void addGenreToMovie(int movieId,int genreId);
    void addActorToMovie(int movieId,int actorId);
     List<Actor> getAllActorByMovieId(int movieId);
}
