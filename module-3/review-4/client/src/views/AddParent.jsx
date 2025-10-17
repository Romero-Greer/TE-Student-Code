import { useState } from "react";
import PetService from "../services/PetService";
import { useNavigate } from "react-router-dom";
import { use } from "react";

export default function AddParent() {
    const [parent, setParent] = useState([]);
    const navigate = useNavigate();

    function submitForm(evt) {
        evt.preventDefault();
        PetService.addParent().then(
            (response) => {
                if(response.status === 200){
                    alert('Parent added!');
                    navigate('/');
                }
            }
        )
    }

    return (
        <>
            <h1>Add Parent</h1>
            <form onSubmit = {submitForm}>
                Name: <input type="text" onChange={ (e) => setParent( {...parent, name: e.target.value} ) } />
                <button type="submit">Save Parent</button>
            </form>    
        </>
    )
}