import { getProducts } from './product.js';
import { addSale } from './sale.js'

function CashRegister() {
    this.allProducts = getProducts();
    this.currentOrder = [];
    this.addProductToOrder = addProductToOrder;
    this.removeProductFromOrder = removeProductFromOrder;
    this.calculateTotal = calculateTotal;
    this.getOrderSummary = orderSummary;
    this.ringUpSale = ringUpSale;

};

function addProductToOrder(productId, quantity) {
    const product = this.allProducts.find(p => p.productId === productId);
    if (!product || product.inventory < quantity) return false;

    const existingItem = this.currentOrder.find(item => item.productId === productId);
    if (existingItem) {
        existingItem.quantity += quantity;
    } else {
        this.currentOrder.push({
            ...product,
            quantity
        });
    }

    product.inventory -= quantity;
    return true;
}

function removeProductFromOrder(productId) {
    const index = this.currentOrder.findIndex(item => item.productId === productId);
    if (index === -1) return false;

    const item = this.currentOrder[index];
    const product = this.allProducts.find(p => p.productId === productId);
    if (product) product.inventory += item.quantity;

    this.currentOrder.splice(index, 1);
    return true;
}

function calculateTotal() {
    return this.currentOrder.reduce((total, item) => total + item.price * item.quantity, 0);
}

function orderSummary() {
    return {
        products: this.currentOrder,
        total: this.calculateTotal()
    };
}

function ringUpSale(paymentType) {
    const itemsForSale = this.currentOrder.map(item => ({
        productId: item.productId,
        quantity: item.quantity,
        subTotal: item.price * item.quantity
    }));

    const total = this.calculateTotal();
    addSale(itemsForSale, total, paymentType);

    this.currentOrder = [];
}

export { CashRegister };