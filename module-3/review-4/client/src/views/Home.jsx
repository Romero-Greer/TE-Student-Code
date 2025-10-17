import { useEffect, useState } from 'react';
import PetService from '../services/PetService';
import { Link } from 'react-router-dom';
import styles from './Home.module.css';

export default function Home() {

    const [pets, setPets] = useState([]);

    useEffect(
        () => getPets(),
        []
    )

    function getPets() {
        PetService.getAllPets().then(
            (response) => {
                setPets(response.data);
            }
        )

    }

    return (
        <>  
            <h1>Animal Friends up for Adoption</h1>

            {
                pets.map(
                    (pet) => (
                        <div key={pet.id} className={styles.petInfo}>
                            <h2>{pet.name}</h2>
                            <p>Weight: {pet.weight} lbs</p>
                            <p>Type: {pet.species}</p>
                            <p>Trained: { String(pet.paperTrained) }</p>
                            <Link to={'/pet/' + pet.id}>Edit or View Details</Link>
                        </div>
                    )
                )
            }
        </>
    )
}