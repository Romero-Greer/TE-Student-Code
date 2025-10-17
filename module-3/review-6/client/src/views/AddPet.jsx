import PetService from '../services/PetService';
import { useState } from 'react';
import { useNavigate } from 'react-router-dom';

export default function AddPet() {

    const [pet, setPet] = useState({});
    const navigate = useNavigate();

    function submitForm(evt) {

        evt.preventDefault();
        PetService.addPet(pet).then(
            (response) => {

                if(response.status === 201) {
                    alert('Pet Added!');
                    navigate('/');
                }
            }
        ).catch(
            (error)=> {
                if(error.response){
                    alert('Invalid Data!');
                }
            }
        )
    }

    return (
        <>
            { JSON.stringify(pet) }
            <h1>Add Pet Form</h1>

            <form onSubmit={submitForm} >
                Name: <input type='text' onChange={ (e) => setPet( {...pet, name: e.target.value} ) } /> <br/><br/>

                Weight: <input type='number' onChange={ (e) => setPet( {...pet, weight: e.target.value} ) }/> <br/><br/>

                Species: <input type='text' onChange={ (e) => setPet( {...pet, species: e.target.value} ) }/> <br/><br/>

                Trained? 
                <select onChange={ (e) => setPet( {...pet, paperTrained: e.target.value} ) }>
                    <option value='true'>Yes</option>
                    <option value='false'>No</option>
                </select> <br/><br/>
                <button type='submit'>Save Pet</button>
            </form>
        </>
    )
}