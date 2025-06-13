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
            personList.add(mapRowToPerson(results));
        }
        return personList;
    }

    @Override
    public Person getPersonById(int id) {
        Person person = null;
        String sql = "SELECT person_id, person_name, birthday, deathday, biography, profile_path, home_page FROM person WHERE person_id = ?";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, id);

        while (results.next()) {
            person = mapRowToPerson(results);
        }
        return person;
    }

    @Override
    public List<Person> getPersonsByName(String name, boolean useWildCard) {
        List<Person> personList = new ArrayList<>();
        String sql = null; //= "SELECT person_id, person_name, birthday, deathday, biography, profile_path, home_page" +
                //" FROM person " +
                //"WHERE person_name = ?";
        String byName = null;
        if (useWildCard) {
            sql = "SELECT person_id, person_name, birthday, deathday, biography, profile_path, home_page FROM person WHERE LOWER(person_name) LIKE LOWER(?)";
            byName = "%" + name + "%";
        } else {
            sql = "SELECT person_id, person_name, birthday, deathday, biography, profile_path, home_page FROM person WHERE LOWER(person_name) = LOWER(?)";
            byName = name;
        }
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, byName);

        while (results.next()) {
            personList.add(mapRowToPerson(results));
        }
        return personList;
    }

    @Override
    public List<Person> getPersonsByCollectionName(String collectionName, boolean useWildCard) {
        List<Person> personList = new ArrayList<>();
        String sql = null;
        String byCollectionName;
        if (useWildCard) {
            sql = "SELECT person_id, person_name, birthday, deathday, biography, profile_path, home_page " +
                    "FROM person " +
                    "WHERE person_name = ?";
            byCollectionName = "%" + collectionName + "%";
        }
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, collectionName);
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
