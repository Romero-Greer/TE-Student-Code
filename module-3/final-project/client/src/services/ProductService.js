import axios from "axios";

export default{
    getAllProducts() {
        return axios.get('/products');
    },
    getProductById({id}) {
        return axios.get('/product/id/' + id);
    },

    addProductToCart(cartProductsObject) {
        return axios.post('/cart-products/add-products', cartProductsObject);
    },

    getCartByUserId({id}) {
        return axios.get('/cart-products/cart-user/' + id);
    },

    getCartDetails(id){
        return axios.get('cart-products/cart-details/' + id);
    },

    removeProduct(cartId, productId) {
        return axios.delete('cart-products/delete-cartProduct/' + cartId + '/' + productId);
    },

    clearCart(id) {
        return axios.delete('cart-products/clear-cart/' + id);
    },

    //ADMIN calls
    addProduct(productObject){
        return axios.post('/add-product', productObject);
    },

    updateProduct(productObject){
        return axios.put('update-product', productObject);
    },

    deleteProduct({id}) {
        return axios.delete('/delete-product/' + id);
    },

    getAllCarts() {
        return axios.get('/cart-products/carts-products');
    }
}