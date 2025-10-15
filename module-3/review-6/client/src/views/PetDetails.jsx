import {useParams, useNavigate} from 'react-router-dom';
import {useEffect, useState} from 'react';
import PetService from '../services/PetService';

export default function PetDetail() {

    const { id } = useParams();
    const [pet, setPet] = useState({});
    const navigate = useNavigate();

    useEffect(
        () => getPet(),
        []
    )

    function getPet() {

        PetService.getPet(id).then(
            (response) => {
                setPet(response.data);
            }
        )
    }

    function updatePet(evt) {
        evt.preventDefault();
        PetService.update(pet).then(
            (response) => {
                if(response.status === 200) {
                    alert('Pet updated!');
                    navigate('/');
                }
            }
        )
    }

    return (
        <>
            <h1>Pet Details for {id}</h1>
            {JSON.stringify(pet)}

            <form onSubmit={updatePet}>
                Weight:
                <input type='number' 
                    value={ pet?.weight?? '' } 
                    onChange= { (e) => setPet( {...pet, weight: e.target.value} ) }
                /> <br/><br/>

                Trained:
                <select 
                    value={ pet.paperTrained === true ? 'true' : pet.paperTrained === false ? 'false' : ''}
                    onChange= { (e) => setPet( {...pet, paperTrained: e.target.value} ) }
                >
                    <option value='true'>YES</option>
                    <option value='false'>NO</option>
                </select>

                <br/><br/>

                <button type='submit'>Submit</button>
            </form>
        </>
    )
}