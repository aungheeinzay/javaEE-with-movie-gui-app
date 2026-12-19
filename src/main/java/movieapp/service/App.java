/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service;

import movieapp.service.impl.ActorServiceImpl;
import movieapp.service.impl.GenreServiceImpl;
import movieapp.service.impl.MovieServiceImpl;

/**
 *
 * @author MSI
 */
public class App {
    private static App singleton;
    MovieService movieService;
    GenreService genreService;
    ActorService actorService;
    private App()
    {
        movieService = new MovieServiceImpl();
        genreService = new GenreServiceImpl();
        actorService = new ActorServiceImpl();
    }
    public static App getSingleton(){
        if(singleton==null){
            singleton = new App();
        }
        return singleton;
    }
    
    public MovieService getMovieService()
    {
        return this.movieService;
    }
    public GenreService getGenreService(){
        return this.genreService; 
    }
    public ActorService getActorService(){
        return this.actorService;
    }
}
