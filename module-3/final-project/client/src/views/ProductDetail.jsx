import { useParams } from "react-router-dom"
import ProductService from "../services/ProductService";
import { useContext, useState, useEffect } from "react";
import styles from "./ProductDetails.module.css";
import { UserContext } from "../context/UserContext";
import { useNavigate } from "react-router-dom";


export default function ProductDetails() {
    

    const {id} = useParams();
    const [product, setProduct] = useState([]);
    const navigate = useNavigate();
    const {user} = useContext(UserContext);

    useEffect(
        () => getProduct(),
        []
    )


    function getProduct(){
        ProductService.getProductById({id}).then(
            (response) => {
                console.log('data: ', response.data);
                setProduct(response.data);
            } 
        )
    }

    function deleteProduct(){
        ProductService.deleteProduct({id}).then(
            (response) => {
                if(response.status === 200) {
                    alert('Product Deleted!');
                    setProduct(response.data);
                    navigate('/');
                }
            }
        )
    }

    function updateProduct(evt){
        evt.preventDefault();

        ProductService.updateProduct(product).then(
            (response) => {
                if(response.status === 200) {
                    alert('Product Updated');
                    setProduct(response.data);
                    navigate('/');
                }
            }
        )
    }
        //<button type="submit" onClick={() => updateProduct(product)}>Edit</button>
        //<button type="submit" onClick={() => deleteProduct({id})}>Delete This Product</button>
    return (
    <> 
        <h1>Product Details for: {product.name}</h1>

        <div className={styles.productCard}>
                <img className= {styles.img} src={product.imageName} alt="Bet you thought there would be an image here lol... Seriously just buy it" />
                <p className={styles.price}>${product.price}</p>
                <p className={styles.description}>{product.description}</p>
                <p className={styles.productSku}>sku# {product.productSku}</p>
                <br />
                {user.role === 'ROLE_ADMIN' && (
                <button type="submit" onClick={() => deleteProduct({id})}>Delete This Product</button>
                )}
        </div>
        <br />
        <br />
        <br />
        <div>
            {user.role === 'ROLE_ADMIN' && (
        <form onSubmit = {updateProduct}>
            <br />
            <h2>Edit Product Details</h2>

            SKU#: <input type="text" 
            value={ product?.productSku?? '' }
            onChange={ (e) => setProduct( {...product, productSku: e.target.value} ) } /> <br /><br />
            Product Name: <input type="text" value={ product?.name?? ''} onChange={ (e) => setProduct( {...product, name: e.target.value} ) } /> <br/><br/> 
            Description: <input type="text" value= {product?.description?? ''} onChange={ (e) => setProduct( {...product, description: e.target.value} ) } /> <br/><br/>
            Price: <input type="number" step= "0.01" value= {product?.price?? ''} onChange={ (e) => setProduct( {...product, price: parseFloat(e.target.value)} ) } /> <br/><br/>
            Image URL: <input type="text" value={product?.imageName?? ''} onChange={ (e) => setProduct( {...product, imageName: e.target.value} ) } /> <br/><br/>

            <button type="submit">Update</button>

        </form>
            )}
        </div>
    </>
    )
}