import { useState } from "react";
import { useNavigate } from "react-router-dom";
import ProductService from "../services/ProductService";


export default function AddProducts() {

    const [product, setProduct] = useState({});
    const navigate = useNavigate();

    function submitForm(evt) {
        evt.preventDefault();

        console.log("Submitting product:", product);

        ProductService.addProduct(product).then(
            (response) => {
                console.log("Submitting product:", product);
                if(response.status === 200) {
                    alert('Product added!')
                }
            }
        ).catch(
            (error) => {
                if(error.response) {
                    alert('Unable to add')
                }
            }
        )
    
    }

    return(
        <>
            { JSON.stringify(product) }
            <h1>Add Product Form</h1>
            <form onSubmit={submitForm}>
                SKU#: <input type="text" onChange={ (e) => setProduct( {...product, productSku: e.target.value} ) } /> <br/><br/>
                Product Name: <input type="text" onChange={ (e) => setProduct( {...product, name: e.target.value} ) } /> <br/><br/> 
                Description: <input type="text" onChange={ (e) => setProduct( {...product, description: e.target.value} ) } /> <br/><br/>
                Price: <input type="number" step= "0.01" onChange={ (e) => setProduct( {...product, price: parseFloat(e.target.value)} ) } /> <br/><br/>
                Image URL: <input type="text" onChange={ (e) => setProduct( {...product, imageName: e.target.value} ) } /> <br/><br/>

                <button type="submit">Add</button>
            </form>

        </>
    )

}