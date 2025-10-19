import ProductService from "../services/ProductService";
import { useParams } from "react-router-dom";
import { useContext, useEffect, useState } from "react";
import { UserContext } from "../context/UserContext";
import styles from "./CartDetails.module.css";

export default function CartDetails() {

    const {user} = useContext(UserContext);
    const {id} = useParams();
    const [cartId, setCartId] = useState(null);
    const [cartProduct, setCartProduct] = useState([]);

    useEffect (
        () => {
        if(user) {
         getCart();
        }
    }, [user]
        
    )

    function getCart() { 

        ProductService.getCartByUserId({id}).then(
            (response) => {
                const cartId = response.data.cartId;
                setCartId(cartId);
                //const cartId = response.data.cartId;
                console.log('TEST 1 cartId set to : ' + cartId);
                //ProductService.getCartDetails(cartId).then(
                ProductService.getCartDetails(cartId).then(
                    (res) => {
                         setCartProduct(res.data);
                         console.log('TEST 2 cartId set to : ' + cartId);
                    }
                 )
            
            }
        )
    }

    function removeProductFromCart(cartItem) {

        ProductService.removeProduct(cartItem.cartId, cartItem.productId).then(
            (response) => {
                if(response.status === 200) {
                    alert('Product Removed!');
                    setCartProduct(response.data);
                    //const newCartProduct = response.data;
                    //setCartProduct(newCartProduct);
                }
            }
        )

    }

    function clearCart(){
        console.log('TEST 3 cartId set to : ' + cartId);
        ProductService.clearCart(cartId).then(
            (response) => {
                if(response.status === 200) {
                    alert('Fresh start, get back to shopping!');
                    setCartProduct([]);
                    console.log('TEST 4 cartId set to : ' + cartId);
                }
            }
        )


    }

    return(
        <>
               {cartProduct.length === 0 ? (
                    <h1>WHY IS THE CART EMPTY?! START SHOPPING!!!</h1>
                ) : (
                    <h1>Time To Check Out {user.username}!</h1>
                )}
            {
                cartProduct.map(
                    (cartItem, index) => (
                        <div key={index} className={styles.cartItems}>
                            <h2 className={styles.name}>{cartItem.name}</h2>
                            <img className= {styles.img} src={cartItem.imageName} alt=" Still no image" />
                            <br />
                            <p className={styles.price}>${cartItem.price}</p>
                            <br />
                            <p className={styles.quantity}>Quantity: {cartItem.quantity}</p>
                            <br />
                            <button type="submit" className={styles.removeProductButton} onClick={()=>removeProductFromCart(cartItem)}>Remove Product</button>
                        </div>
                    )
                )
            
            }
            <br />
            <br />
            <br />

            <div>
                <button type="submit" onClick={() => clearCart()}>Clear Cart</button>
            </div>
        </>
    )
}