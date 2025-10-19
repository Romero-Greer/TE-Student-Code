import { useState, useEffect } from "react";
import ProductService from "../services/ProductService";
import styles from "./AllCarts.module.css";

export default function AllCarts() {

    const [carts, setCarts] = useState([]);

    useEffect(
        () => getAllCarts(),
        []
    )

    function getAllCarts(){
        ProductService.getAllCarts().then(
            (response) => {
                setCarts(response.data);
            }
        )
    }


    return(
        <>
            <h1>All Carts</h1>
            <div className={styles.cartsItems}>
                {
                    carts.map(
                        (cart, cartProductsId) => (
                            <div key={cartProductsId} className={styles.carts}>
                                <h2 className={styles.cartId}>Cart Id: {cart.cartId}</h2>
                                <br />
                                
                                <p className={styles.userId}>User: Id- {cart.userId} | Username- {cart.username}</p>
                                
                                <p className={styles.productId}>Product: Id- {cart.productId} | Product Name- {cart.name}</p>
                                
                                <p className={styles.quantity}>Quantity: {cart.quantity}</p>
                            </div>
                        )

                    )
                }
            </div>
        </>
    )
}