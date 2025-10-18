import { useParams } from "react-router-dom"
import ProductService from "../services/ProductService";
import { useState, useEffect } from "react";
import styles from "./ProductDetails.module.css";
import { use } from "react";


export default function ProductDetails() {
    

    const {id} = useParams();
    const [product, setProduct] = useState([]);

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
        
    return (
    <> 
        <h1>Product Details for: {product.name}</h1>

        <div className={styles.productCard}>
                <img className= {styles.img} src={product.imageName} alt="Bet you thought there would be an image here lol... Seriously just buy it" />
                <p className={styles.price}>{product.price}</p>
                <p className={styles.description}>{product.description}</p>
                <p className={styles.productSku}>{product.productSku}</p>
        </div>
        
    </>
    )
}