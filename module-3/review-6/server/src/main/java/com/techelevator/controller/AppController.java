package com.techelevator.controller;

import com.techelevator.dao.PetDAO;
import com.techelevator.model.AdoptionDTO;
import com.techelevator.model.Parent;
import com.techelevator.model.Pet;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin

public class AppController {

    @Autowired
    private PetDAO petDAO;
    // in your lecture material this was done in a constructor, achieves same thing

    @RequestMapping(path="/pets", method = RequestMethod.GET)
    public List<Pet> allPets() {
        return petDAO.getPets();
    }

    @RequestMapping(path="/pet/{id}", method = RequestMethod.GET)
    public Pet getPet(@PathVariable int id) {
        return petDAO.getPet(id);
    }

    @RequestMapping(path="/update-pet", method = RequestMethod.PUT)
    public Pet updatePet(@RequestBody Pet pet) {
        return petDAO.updatePet(pet);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @RequestMapping(path="/add-pet", method = RequestMethod.POST)
    public Pet addPet(@RequestBody @Valid Pet pet) {
        return petDAO.savePet(pet);
    }

    //TODO: Post for new parent
    @RequestMapping(path="/parents", method=RequestMethod.GET)
    public List<Parent> getAllParents() {
        return petDAO.getParents();
    }

    @RequestMapping(path="/parent/{id}", method=RequestMethod.GET)
    public Parent getParent(@PathVariable int id) {
        return petDAO.getParent(id);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @RequestMapping(path="/add-parent", method=RequestMethod.POST)
    public Parent addParent(@RequestBody Parent parent) {
        return petDAO.addParent(parent);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @RequestMapping(path="/adopt", method=RequestMethod.PUT)
    public void adopt(@RequestBody AdoptionDTO adoptionDTO) {
        petDAO.link(adoptionDTO.getParentId(), adoptionDTO.getPetId());
    }

}
