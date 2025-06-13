package com.techelevator.movies.dao;

import com.techelevator.movies.model.Genre;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcGenreDao implements GenreDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcGenreDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Genre> getGenres() {
        List<Genre> genreList = new ArrayList<>();
        String sql = "SELECT genre_id, genre_name FROM genre";
        SqlRowSet result = jdbcTemplate.queryForRowSet(sql);

        while (result.next()) {
            int genreId = result.getInt("genre_id");
            String genreName = result.getString("genre_name");
            Genre genre = new Genre(genreId, genreName);
            genreList.add(genre);
        }
        return genreList;
    }

    @Override
    public Genre getGenreById(int id) {
        String sql = "SELECT genre_id, genre_name FROM genre WHERE genre_id = ?";
        SqlRowSet result = jdbcTemplate.queryForRowSet(sql, id);

        if (result.next()) {
            int genreId = result.getInt("genre_id");
            String genreName = result.getString("genre_name");
            Genre genreById = new Genre(genreId, genreName);
            return genreById;
        }
        return null;
    }

    @Override
    public List<Genre> getGenresByName(String name, boolean useWildCard) {
        List<Genre> genreList = new ArrayList<>();
        String sql = null; //"SELECT genre_id, genre_name FROM genre";
        String byName = null;

        if (useWildCard) {
            sql = "SELECT genre_id, genre_name FROM genre WHERE LOWER(genre_name) LIKE LOWER(?)";
            byName = "%" + name + "%";
        } else {
            sql = "SELECT genre_id, genre_name FROM genre WHERE LOWER(genre_name) = LOWER(?)";
            byName = name;
        }

        SqlRowSet result = jdbcTemplate.queryForRowSet(sql, byName);

        while (result.next()) {
            int genreId = result.getInt("genre_id");
            String genreName = result.getString("genre_name");
            Genre genre = new Genre(genreId, genreName);
            genreList.add(genre);
        }
        return genreList;
    }
}
