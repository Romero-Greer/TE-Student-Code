import ProductService from "../services/ProductService";
import { useParams } from "react-router-dom";
import { useContext, useEffect, useState } from "react";
import { UserContext } from "../context/UserContext";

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
    //How do i fix the id in the url to not be /:id and actually show the cartId. I feel like this is simple.

    function getCart(id) { 

        ProductService.getCartByUserId(user.userId).then(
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
            <h1>Time To Check Out {user.username}!</h1>
            {
                cartProduct.map(
                    (cartItem, index) => (
                        <div key={index} /*className={styles.cartItems}*/>
                            <h2>{cartItem.name}</h2>
                            <p>{cartItem.price}</p>
                            <p>{cartItem.quantity}</p>
                            <button type="submit" /*className={styles.removeProductButton}*/ onClick={()=>removeProductFromCart(cartItem)}>Remove Product</button>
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