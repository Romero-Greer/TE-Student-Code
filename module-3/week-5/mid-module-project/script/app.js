/*
    app.js

*/
document.addEventListener('DOMContentLoaded', () => {
    const container = document.getElementById('product-cards');
    const products = productService.getProducts();

    products.forEach(product => {

        const item = document.createElement('article');
        item.classList.add('product-card');

        const sku = document.createElement('div');
        sku.classList.add('sku');
        sku.textContent = product.productSku;

        const name = document.createElement('div');
        name.classList.add('name', 'action');
        name.setAttribute('data-id', product.productId);
        name.textContent = product.name;

        const description = document.createElement('div');
        description.classList.add('description');
        description.textContent = product.description;

        const price = document.createElement('div');
        price.classList.add('price');
        price.textContent = new Intl.NumberFormat('en-US', {
            currency: 'USD',
            style: 'currency',
        }).format(product.price);

        const imageDiv = document.createElement('div');
        imageDiv.classList.add('product-image');
        const img = document.createElement('img');
        img.setAttribute('src', product.imageName);
        imageDiv.appendChild(img);

        const cartDiv = document.createElement("div");
        cartDiv.classList.add("cart");
        const icon = document.createElement("i");
        icon.classList.add("fa-solid", "fa-cart-plus", "icon", "action");
        icon.setAttribute("title", "Add item to cart");
        cartDiv.appendChild(icon);

        item.appendChild(sku);
        item.appendChild(name);
        item.appendChild(description);
        item.appendChild(price);
        item.appendChild(imageDiv);
        item.appendChild(cartDiv);

        container.appendChild(item);
    });

    const productNames = document.querySelectorAll('.name');

    productNames.forEach(nameEl => {
        nameEl.addEventListener('click', () => {
        const id = nameEl.getAttribute('data-id');
        const products = productService.getProducts();
        const product = products.find(p => p.productId == id);

        if (product) {
        window.alert(product.description);
        }
        });
    });

    const cartIcons = document.querySelectorAll('.cart .action');

    cartIcons.forEach(cIcon => {
        cIcon.addEventListener('click', () => {
        const id = parseInt(cIcon.getAttribute('data-id'));
        const products = productService.getProducts();

        const product = products.find(p => p.productId === id);

        if (product) {
        window.alert(`${product.name} has been added to your cart!`);
        }
        });
    });

    const searchBar = document.getElementById('search-bar');

    searchBar.addEventListener('keyup', () => {
        const searchTerm = searchBar.value.trim();
        let filteredProducts;

        if (searchTerm) {
            filteredProducts = productService.searchProducts(searchTerm);
        } else {
            filteredProducts = productService.getProducts();
        }
    });
    

    //const cartIcon = document.querySelectorAll('.cart');
    //cartIcon.forEach(cIcon => {
    //    cIcon.addEventListener()
    //})
});