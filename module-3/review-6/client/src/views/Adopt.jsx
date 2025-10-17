import { useState, useEffect } from 'react';
import PetService from '../services/PetService';
import { useNavigate } from 'react-router-dom';

export default function Adopt() {
    const [adoptionData, setAdoptionData] = useState({});
    const [parents, setParents] = useState([]);
    const [pets, setPets] = useState([]);

    const [selectedPetId, setSelectedPetId] = useState(0);
    const [selectedParentId, setSelectedParentId] = useState(0);

    const navigate = useNavigate();
    useEffect(
        () => loadData(), []
    )

    function loadData() {
        PetService.getAllPets().then(
            (response) => {
                setPets(response.data);
            }
        )

        PetService.getAllParents().then(
            (response) => {
                setParents(response.data);
            }
        )

    }

    function adopt(evt) {

        evt.preventDefault();

        const adoptionData = {
            parentId : selectedParentId,
            petId : selectedPetId
        }

        PetService.adopt(adoptionData).then(
            (response) => {
                if(response.status === 204) {
                    alert('pet adopted')
                    navigate("/");
                }
            }
        )

    }

    return (
        <>
            <div>
                {JSON.stringify(pets)}
            </div>

            <div>
                {JSON.stringify(parents)}
            </div>

            <form onSubmit={adopt}>
                Pet:
                <select onChange={ (e) => setSelectedPetId(e.target.value) }>
                    <option value="">-- Select Pet --</option>
                    {pets.map((p) => (
                        <option key={p.id} value={p.id}>{p.name}</option>
                    ))}
                </select>

                Pawrent:
                <select onChange={ (e) => setSelectedParentId(e.target.value) }>
                    <option value="">-- Select Pet --</option>
                    {parents.map((p) => (
                        <option key={p.id} value={p.id}>{p.name}</option>
                    ))}
                </select>

                <button type='submit'>Adopt!</button>

            </form>
        </>
    )
}