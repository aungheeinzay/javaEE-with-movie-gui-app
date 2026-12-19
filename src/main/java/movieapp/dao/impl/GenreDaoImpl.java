package movieapp.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import movieapp.dao.model.Genre;
import movieapp.dao.GenreDAO;

public class GenreDaoImpl extends BaseDao implements GenreDAO {

    @Override
    public ArrayList<Genre> getAllGenre() {

        ArrayList<Genre> genres = new ArrayList<>();

        String sql = "SELECT id, name FROM genre";

        try (
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet result = stmt.executeQuery()
        ) {

            while (result.next()) {
                int id = result.getInt("id");
                String name = result.getString("name");

                genres.add(new Genre(id, name));
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Load genres failed", ex);
        }

        return genres;
    }

    @Override
    public void addGenre(Genre genre) {

        String sql = "INSERT INTO genre(name) VALUES(?)";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, genre.name());
            stmt.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException("Add genre failed", ex);
        }
    }

    @Override
    public void deleteGenre(int id) {
        deleteById("genre", id);
    }

    @Override
    public void updateGenre(Genre genre) {

        String sql = "UPDATE genre SET name=? WHERE id=?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, genre.name());
            stmt.setInt(2, genre.id());
            stmt.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException("Update genre failed", ex);
        }
    }
    
    @Override
    public ArrayList<Genre> getAllGenreByMovieId(int id){
        ArrayList<Genre> genres = new ArrayList();
        String sql ="""
                    SELECT movie.id,movie.title,genre.name
                    FROM movie_db.movie_genre
                    INNER JOIN movie
                    ON movie_genre.movie_id=movie.id
                    INNER JOIN genre
                    ON movie_genre.genre_id=genre.id
                    WHERE movie_id = ?
                    """;
        try(PreparedStatement stmt = con.prepareStatement(sql))
        {
            stmt.setInt(1,id);
            ResultSet result =stmt.executeQuery();
            while(result.next()){
                int ID = result.getInt("id");
                String name =result.getString("name");
                genres.add(new Genre(ID,name));
            }
            result.close();
        }
        catch(SQLException ex){
            ex.printStackTrace();
        }
        return genres;
    }
}
