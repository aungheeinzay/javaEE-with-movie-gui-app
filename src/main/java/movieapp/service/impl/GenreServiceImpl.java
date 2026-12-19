/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service.impl;

import java.util.ArrayList;
import movieapp.dao.GenreDAO;
import movieapp.dao.impl.GenreDaoImpl;
import movieapp.dao.model.Genre;
import movieapp.service.GenreService;

/**
 *
 * @author MSI
 */
public class GenreServiceImpl implements GenreService{
    GenreDAO gen = new GenreDaoImpl();
    @Override
    public ArrayList<Genre> getAllGenre() {
      return this.gen.getAllGenre();
    }

    @Override
    public void addGenre(String name) {
        
    this.gen.addGenre(new Genre(0,name));
    }

    @Override
    public void deleteGenre(int id) {
        this.gen.deleteGenre(id);
    }
    @Override
    public void updateGenre(Genre genre) {
        this.gen.updateGenre(genre);
    }
    
    @Override
    public ArrayList<Genre> getAllGenreByMovieId(int id){
        return this.gen.getAllGenreByMovieId(id);
    }
}
