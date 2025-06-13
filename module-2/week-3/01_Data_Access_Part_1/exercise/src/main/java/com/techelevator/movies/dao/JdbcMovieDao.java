package com.techelevator.movies.dao;

import com.techelevator.movies.model.Movie;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class JdbcMovieDao implements MovieDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcMovieDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Movie> getMovies() {
        List<Movie> movieList = new ArrayList<>();
        String sql = "SELECT movie_id, title, overview, tagline, poster_path, home_page, release_date, length_minutes, director_id, collection_id FROM movie";
        SqlRowSet result = jdbcTemplate.queryForRowSet(sql);

        while (result.next()) {
            int movieId = result.getInt("movie_id");
            String title = result.getString("title");
            String overview = result.getString("overview");
            String tagline = result.getString("tagline");
            String posterPath = result.getString("poster_path");
            String homePage = result.getString("home_page");
            LocalDate releaseDate = result.getDate("release_date").toLocalDate();
            int lengthMinutes = result.getInt("length_minutes");
            int directorId = result.getInt("director_id");
            int collectionId = result.getInt("collection_id");
            Movie movie = new Movie(movieId, title, overview, tagline, posterPath, homePage, releaseDate, lengthMinutes, directorId, collectionId);
            movieList.add(movie);
        }
        return movieList;
    }

    @Override
    public Movie getMovieById(int id) {
        String sql = "SELECT movie_id, title, overview, tagline, poster_path, home_page, release_date, length_minutes, director_id, collection_id FROM movie WHERE movie_id = ?";
        SqlRowSet result = jdbcTemplate.queryForRowSet(sql, id);

        if (result.next()){
            int movieId = result.getInt("movie_id");
            String title = result.getString("title");
            String overview = result.getString("overview");
            String tagline = result.getString("tagline");
            String posterPath = result.getString("poster_path");
            String homePage = result.getString("home_page");
            LocalDate releaseDate = result.getDate("release_date").toLocalDate();
            int lengthMinutes = result.getInt("length_minutes");
            int directorId = result.getInt("director_id");
            int collectionId = result.getInt("collection_id");
            return new Movie(movieId, title, overview, tagline, posterPath, homePage, releaseDate, lengthMinutes, directorId, collectionId);
        }
        return null;
    }

    @Override
    public List<Movie> getMoviesByTitle(String title, boolean useWildCard) {
        List<Movie> movieList = new ArrayList<>();
        String sql = null; //"SELECT movie_id, title, overview, tagline, poster_path, home_page, release_date, length_minutes, director_id, collection_id FROM movie";
        String byTitle = null;

        if (useWildCard){
            sql = "SELECT movie_id, title, overview, tagline, poster_path, home_page, release_date, length_minutes, director_id, collection_id FROM movie WHERE LOWER(title) LIKE LOWER(?)";
            byTitle = "%" + title + "%";
        } else {
            sql = "SELECT movie_id, title, overview, tagline, poster_path, home_page, release_date, length_minutes, director_id, collection_id FROM movie WHERE LOWER(title) = LOWER(?)";
            byTitle = title;
        }
        SqlRowSet result = jdbcTemplate.queryForRowSet(sql, byTitle);

        while (result.next()) {
            int movieId = result.getInt("movie_id");
            String movieTitle = result.getString("title");
            String overview = result.getString("overview");
            String tagline = result.getString("tagline");
            String posterPath = result.getString("poster_path");
            String homePage = result.getString("home_page");
            LocalDate releaseDate = result.getDate("release_date").toLocalDate();
            int lengthMinutes = result.getInt("length_minutes");
            int directorId = result.getInt("director_id");
            int collectionId = result.getInt("collection_id");
            Movie movie = new Movie(movieId, movieTitle, overview, tagline, posterPath, homePage, releaseDate, lengthMinutes, directorId, collectionId);
            movieList.add(movie);
        }
        return movieList;
    }

    @Override
    public List<Movie> getMoviesByDirectorNameAndBetweenYears(String directorName, int startYear,
                                                              int endYear, boolean useWildCard) {
        List<Movie> movieList = new ArrayList<>();
        String sql = null; //"SELECT movie_id, title, overview, tagline, poster_path, home_page, release_date, length_minutes, director_id, collection_id FROM movie";
        String byDirectorName = null;

        if (useWildCard){
            sql = "SELECT movie_id, title, overview, tagline, poster_path, movie.home_page, release_date, length_minutes, director_id, collection_id"
            + " FROM movie"
            + " JOIN person ON person_id = director_id"
            + " WHERE LOWER(person_name) LIKE LOWER(?) " +
                    " AND release_date BETWEEN ? AND ?"
            + " ORDER BY release_date ASC";
            byDirectorName = "%" + directorName + "%";
        } else {
            sql = "SELECT movie_id, title, overview, tagline, poster_path, movie.home_page, release_date, length_minutes, director_id, collection_id " +
                    " FROM movie " +
                    " JOIN person ON person_id = director_id " +
                    " WHERE LOWER(person_name) = LOWER(?) " +
                    " AND release_date BETWEEN ? AND ? " +
                    " ORDER BY release_date ASC";
            byDirectorName = directorName;
        }

        LocalDate startDate = LocalDate.of(startYear, 1, 1);
        LocalDate endDate = LocalDate.of(endYear, 12, 31);
        SqlRowSet result = jdbcTemplate.queryForRowSet(sql, byDirectorName, startDate, endDate);

        while (result.next()) {
            int movieId = result.getInt("movie_id");
            String movieTitle = result.getString("title");
            String overview = result.getString("overview");
            String tagline = result.getString("tagline");
            String posterPath = result.getString("poster_path");
            String homePage = result.getString("home_page");
            LocalDate releaseDate = result.getDate("release_date").toLocalDate();
            int lengthMinutes = result.getInt("length_minutes");
            int directorId = result.getInt("director_id");
            int collectionId = result.getInt("collection_id");
            Movie movie = new Movie(movieId, movieTitle, overview, tagline, posterPath, homePage, releaseDate, lengthMinutes, directorId, collectionId);
            movieList.add(movie);
        }
        return movieList;
    }
}
