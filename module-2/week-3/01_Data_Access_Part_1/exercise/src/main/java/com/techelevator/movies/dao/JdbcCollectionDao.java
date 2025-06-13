package com.techelevator.movies.dao;

import com.techelevator.movies.model.Collection;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcCollectionDao implements CollectionDao{

    private final JdbcTemplate jdbcTemplate;

    public JdbcCollectionDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Collection> getCollections() {
        List<Collection> collections = new ArrayList<>();
        String sql = "SELECT collection_id, collection_name FROM collection";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
        while (results.next()) {
            int collectionId = results.getInt("collection_id");
            String collectionName = results.getString("collection_name");
            Collection collection = new Collection(collectionId, collectionName);
            collections.add(collection);
        }
        return collections;
    }

    @Override
    public Collection getCollectionById(int id) {
        String sql = "SELECT collection_id, collection_name FROM collection WHERE collection_id = ?";
        SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql, id);

        if (rowSet.next()) {
            int collectionId = rowSet.getInt("collection_id");
            String collectionName = rowSet.getString("collection_name");
            Collection collection = new Collection(collectionId, collectionName);
            return collection;
        }
        return null;
                //new Collection(-1, "Not implemented yet");
    }

    @Override
    public List<Collection> getCollectionsByName(String name, boolean useWildCard) {
        List<Collection> collectionList = new ArrayList<>();
        String sql = null; //= "SELECT collection_id, collection_name FROM collection WHERE collection_name LIKE ?";
        String byName = null;

        if (useWildCard) {
            sql = "SELECT collection_id, collection_name FROM collection WHERE LOWER(collection_name) LIKE LOWER(?)";
            byName = "%" + name + "%";
        } else {
            sql = "SELECT collection_id, collection_name FROM collection WHERE LOWER(collection_name) = (?)";
            byName = name;
        }
        SqlRowSet result = jdbcTemplate.queryForRowSet(sql, byName);

        while (result.next()) {
            int collectionId = result.getInt("collection_id");
            String collectionName = result.getString("collection_name");
            Collection collection = new Collection(collectionId, collectionName);
            collectionList.add(collection);
        }
        return collectionList;
    }
}
