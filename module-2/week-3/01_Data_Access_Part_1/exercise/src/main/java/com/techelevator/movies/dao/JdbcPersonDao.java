package com.techelevator.movies.dao;

import com.techelevator.movies.model.Person;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcPersonDao implements PersonDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcPersonDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Person> getPersons() {
        List<Person> personList = new ArrayList<>();
        String sql = "SELECT person_id, person_name, birthday, deathday, biography, profile_path, home_page FROM person";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        while (results.next()) {
            personList = mapRowToPerson(results);
        }
        return null;
    }

    @Override
    public Person getPersonById(int id) {
        return new Person(-1, "Not implemented yet", null, null, "", "", "");
    }

    @Override
    public List<Person> getPersonsByName(String name, boolean useWildCard) {
        return null;
    }

    @Override
    public List<Person> getPersonsByCollectionName(String collectionName, boolean useWildCard) {
        return null;
    }
    private Person mapRowToPerson(SqlRowSet results) {
        Person person = new Person();
        person.setId(results.getInt("person_id"));
        person.setName(results.getString("person_name"));
        if (results.getDate("birthday") != null) {
            person.setBirthday(results.getDate("birthday").toLocalDate());
        }
        if (results.getDate("deathday") != null) {
            person.setDeathDate(results.getDate("deathday").toLocalDate());
        }
        if (results.getString("biography") != null) {
            person.setBiography(results.getString("biography"));
        }
        if (results.getString("profile_path") != null) {
            person.setProfilePath(results.getString("profile_path"));
        }
        if (results.getString("home_page") != null) {
            person.setHomePage(results.getString("home_page"));
        }
        return person;
    }
}
