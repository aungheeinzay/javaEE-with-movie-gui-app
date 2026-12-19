/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service.impl;

import java.util.ArrayList;
import java.util.List;
import movieapp.dao.MovieActorDao;
import movieapp.dao.MovieDao;
import movieapp.dao.MovieGenreDAO;
import movieapp.dao.impl.MovieActorDaoImpl;

import movieapp.dao.impl.MovieDaoImpl;
import movieapp.dao.impl.MovieGenreDaoImpl;
import movieapp.dao.model.Actor;
import movieapp.dao.model.Movie;
import movieapp.service.MovieService;

/**
 *
 * @author MSI
 */
public class MovieServiceImpl implements MovieService {
    MovieDao dao = new MovieDaoImpl();
    MovieGenreDAO mgDao = new MovieGenreDaoImpl();
    MovieActorDao maDao = new MovieActorDaoImpl();
    @Override
    public ArrayList<Movie> getAllMovie(){
        return this.dao.getAllMovie();
    }
    
    @Override
    public void addMovie(String title,int year){
        this.dao.addMovie(new Movie(0,title,year));
    }
    
    @Override
    public void deleteMovieById(int id){
        this.dao.deleteMovieById(id);
    }
    
    @Override
    public void updateMovie(Movie movie){
        this.dao.updateMovie(movie);
    }

    @Override
    public void addGenreToMovie(int movieId, int genreId) {
        this.mgDao.saveMovieGenre(movieId, genreId);
    }

    @Override
    public void addActorToMovie(int movieId, int actorId) {
        this.maDao.addActortoMovie(movieId, actorId);
    }

    @Override
    public List<Actor> getAllActorByMovieId(int movieId) {
        return this.maDao.getAllActorForMovie(movieId);
    }
}
