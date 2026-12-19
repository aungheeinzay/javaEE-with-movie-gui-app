/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service;

import java.util.ArrayList;
import movieapp.dao.model.Genre;

/**
 *
 * @author MSI
 */
public interface GenreService {
    ArrayList<Genre> getAllGenre();
    ArrayList<Genre> getAllGenreByMovieId(int id);
    void addGenre(String name);
    void deleteGenre(int id);
    void updateGenre(Genre genre);
}
 