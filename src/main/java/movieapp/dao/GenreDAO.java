/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.dao;

import java.util.ArrayList;
import movieapp.dao.model.Genre;

/**
 *
 * @author MSI
 */

    
public interface GenreDAO{
    ArrayList<Genre> getAllGenre();
    ArrayList<Genre> getAllGenreByMovieId(int id);
    void addGenre(Genre genre);
    void deleteGenre(int id);
    void updateGenre(Genre genre);
}

