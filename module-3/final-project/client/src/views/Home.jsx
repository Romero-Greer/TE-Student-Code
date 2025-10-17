import { useContext, useEffect, useState } from "react"
import ProductService from "../services/ProductService";
import styles from "./Home.module.css";
import { Link } from "react-router-dom";
import { UserContext } from "../context/UserContext";


export default function Home() {

    const [products, setProducts] = useState([]);
    const { user } = useContext(UserContext);


    useEffect(
        ()=> getProducts(),
        []
    )

    function getProducts() {
        ProductService.getAllProducts().then(
            (response) => {
            setProducts(response.data);
            }
        )

    }

    function addToCart(product){
        if(!user){
            alert('Hurry and login before this product is gone!');
            return;
        }
        
        const cartProduct = {
            userId: user.userId,
            productId: product.productId,
            quantity: 1
        };
        //console.log("payload being sent:", cartProduct);


        ProductService.addProductToCart(cartProduct).then(
            (response) => {
                if(response.status === 200) {
                    alert('Product waiting in cart!')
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

    return (
        <>
            <h1>Welcome to our Galaxy Store</h1>

            {
                products.map(
                    (product) => (
                        <div key={product.productId} className = {styles.products}>
                            <h2>{product.name}</h2>
                            <p>{product.description}</p>
                            <p>${product.price}</p>
                            <Link to={'/product/' + product.productId}>View or Edit Product Details</Link>
                            <br /> <br />
                            <button type="submit" className={styles.addToCartButton} onClick={() => addToCart(product)}>Add To Cart</button>
                        </div>
                    )
                
                )
            }
        </>
    )
}