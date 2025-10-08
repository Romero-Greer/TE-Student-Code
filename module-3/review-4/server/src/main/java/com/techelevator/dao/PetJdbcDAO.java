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

    @Override
    public List<Parent> getParents() {
        return null;
    }

    @Override
    public Parent getParent(int parentId) {
        return null;
    }

    @Override
    public Parent addParent(Parent parent) {
        return null;
    }

    @Override
    public void link(int parentId, int petId) {

    }
}
