package com.techelevator.dao;

import com.techelevator.model.Parent;
import com.techelevator.model.Pet;

import java.util.List;

public interface PetDAO {

    public List<Pet> getPets();

    public Pet getPet(int petId);

    public Pet savePet(Pet petToSave);

    public Pet updatePet(Pet petToUpdate);

    public List<Parent> getParents();

    public Parent getParent(int parentId);

    public Parent addParent(Parent parent);

    public void link(int parentId, int petId);
}
