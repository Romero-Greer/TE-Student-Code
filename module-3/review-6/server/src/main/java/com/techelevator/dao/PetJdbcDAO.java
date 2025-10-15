package com.techelevator.dao;

import com.techelevator.model.Parent;
import com.techelevator.model.Pet;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Component
public class PetJdbcDAO implements PetDAO {

    private JdbcTemplate template;

    public PetJdbcDAO(DataSource ds) {
        template = new JdbcTemplate(ds);
    }

    private Pet mapRowToPet(SqlRowSet rowSet) {
        Pet pet = new Pet();

        pet.setId(rowSet.getInt("id"));
        pet.setName(rowSet.getString("name"));
        pet.setWeight(rowSet.getInt("weight"));
        pet.setSpecies(rowSet.getString("species"));
        pet.setPaperTrained(rowSet.getBoolean("paper_trained"));
        pet.setParent(rowSet.getInt("parent_id"));

        return pet;
    }


    @Override
    public List<Pet> getPets() {

        List<Pet> pets = new ArrayList<>();
        String sql = "SELECT * FROM pet;";

        SqlRowSet results = template.queryForRowSet(sql);

        while(results.next()) {

            Pet pet = mapRowToPet(results);
            pets.add(pet);
        }

        return pets;
    }

    @Override
    public Pet getPet(int petId) {

        Pet pet = null;

        String sql = "SELECT * FROM pet where id = ?";

        SqlRowSet results = template.queryForRowSet(sql, petId);

        if(results.next()) {
            pet = mapRowToPet(results);
        }

        return pet;
    }

    @Override
    public Pet savePet(Pet petToSave) {

        String sql = "INSERT INTO pet(name, weight, species, paper_trained, parent_id) VALUES(?, ?, ?, ?, ?) RETURNING id;";

        int newPetId = -1;

        newPetId = template.queryForObject(sql, Integer.class,
                petToSave.getName(),
                petToSave.getWeight(),
                petToSave.getSpecies(),
                petToSave.isPaperTrained(),
                1
                );

        return getPet(newPetId);
    }

    @Override
    public Pet updatePet(Pet petToUpdate) {

        String sql = "UPDATE pet SET weight = ?, paper_trained = ? WHERE id = ?";

        template.update(sql, petToUpdate.getWeight(), petToUpdate.isPaperTrained(), petToUpdate.getId());

        return getPet(petToUpdate.getId());
    }

    public Parent mapRowToParent(SqlRowSet results) {
        Parent parent = new Parent();
        parent.setId( results.getInt("id") );
        parent.setName( results.getString("name"));

        return parent;
    }

    @Override
    public List<Parent> getParents() {
        // Hibernate
        String sql = "SELECT * FROM parent;";
        List<Parent> parents = new ArrayList<>();

        SqlRowSet results = template.queryForRowSet(sql);

        while(results.next()) {
            Parent parent = mapRowToParent(results);
            parents.add(parent);
        }

        return parents;
    }

    @Override
    public Parent getParent(int parentId) {

        String sql = "SELECT * from parent where id = ?";
        Parent parent = null;

        SqlRowSet results = template.queryForRowSet(sql, parentId);

        if(results.next()) {
            parent = mapRowToParent(results);
        }

        return parent;
    }

    @Override
    public Parent addParent(Parent parent) {

        String sql = "INSERT INTO parent(name) VALUES(?) RETURNING id;";

        int newParentId = template.queryForObject(sql, int.class, parent.getName() );

        return getParent(newParentId);
    }

    @Override
    public void link(int parentId, int petId) {
        System.out.println(parentId);
        System.out.println(petId);
        String sql = "UPDATE pet SET parent_id = ? WHERE id = ?";

        template.update(sql, parentId, petId);
    }
}
