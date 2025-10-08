import axios from 'axios';

export default {

    getAllPets() {
        return axios.get('/pets');
    }, 

    addPet(petObject) {
        return axios.post('/add-pet', petObject);
    }
}