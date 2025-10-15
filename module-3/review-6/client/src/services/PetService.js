import axios from 'axios';

export default {

    getAllPets() {
        return axios.get('/pets');
    }, 

    addPet(petObject) {
        return axios.post('/add-pet', petObject);
    }, 

    getPet(id) {
        return axios.get('/pet/' + id);
    },

    update(petObject) {
        return axios.put('/update-pet', petObject);
    },

    addParent(parentObject) {
        return axios.post('/add-parent', parentObject);
    },

    getAllParents() {
        return axios.get('/parents');
    },

    adopt(adoptionData) {
        return axios.put('/adopt', adoptionData);
    }


}