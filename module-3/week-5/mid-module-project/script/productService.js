let productService = {
  allProducts: [
    {
      "productId": 1,
      "productSku": "MUG-023",
      "name": "Solar Geeks coffee mug",
      "description": "Start your day off right!",
      "price": 14.99,
      "imageName": "img/product_350x250.jpg"
    },
    {
      "productId": 2,
      "productSku": "YET-001",
      "name": "Solar Geeks Yeti",
      "description": "Keep cool all day long.",
      "price": 21.99,
      "imageName": "img/product_350x250.jpg"
    },
    {
      "productId": 3,
      "productSku": "ART-256",
      "name": "Galactic poster",
      "description": "Beautiful view of a galaxy",
      "price": 9.59,
      "imageName": "img/product_350x250.jpg"
    },
    {
      "productId": 4,
      "productSku": "TOY-978",
      "name": "Toy rocket",
      "description": "To infinite imagination",
      "price": 39.99,
      "imageName": "img/product_350x250.jpg"
    },
    {
      "productId": 5,
      "productSku": "EAT-235",
      "name": "Astronaut ice cream",
      "description": "As cold as space",
      "price": 5.79,
      "imageName": "img/product_350x250.jpg"
    },
    {
      "productId": 6,
      "productSku": "HAT-928",
      "name": "Solar Geeks baseball cap",
      "description": "Look stylish with our logo",
      "price": 16.89,
      "imageName": "img/product_350x250.jpg"
    },
    {
      "productId": 7,
      "productSku": "LIT-612",
      "name": "Intro to Astrophysics",
      "description": "Learn about astrophysics",
      "price": 7.99,
      "imageName": "img/product_350x250.jpg"
    }
  ],

  getProducts() {
    return this.allProducts;
  },

  searchProducts(searchTerm) {
    const term = searchTerm.toLowerCase();

    return this.allProducts.filter(product => 
      product.name.toLowerCase().includes(term)
    );
  }

};

//Just in case i messed something up:

//<article class="product-card">
//<div class="sku">SKU-001</div>
//<div class="price">$1.99</div>
//<div class="product-name action" data-id="1">A super product</div>
//<div class="product-image">
//  <img src="img/product_350x250.jpg">
//</div>
//<div class="cart">
//  <i class="fa-solid fa-cart-plus icon action" title="Add item to cart"></i>
//</div>
//</article>
//<article class="product-card">
//<div class="sku">SKU-002</div>
//<div class="price">$2.99</div>
//<div class="product-name action" data-id="2">A super-duper product</div>
//<div class="product-image">
//  <img src="img/product_350x250.jpg">
//</div>
//<div class="cart">
//  <i class="fa-solid fa-cart-plus icon action" title="Add item to cart"></i>
//</div>
//</article>
//<article class="product-card">
//<div class="sku">SKU-003</div>
//<div class="price">$3.99</div>
//<div class="product-name action" data-id="3">A super-duper-duper product</div>
//<div class="product-image">
//  <img src="img/product_350x250.jpg">
//</div>
//<div class="cart">
//  <i class="fa-solid fa-cart-plus icon action" title="Add item to cart"></i>
//</div>
//</article>
//<article class="product-card">
//<div class="sku">SKU-004</div>
//<div class="price">$4.99</div>
//<div class="product-name action" data-id="4">A super-duper-duper-duper product. I mean, a really awesome product. </div>
//<div class="product-image">
//  <img src="img/product_350x250.jpg">
//</div>
//<div class="cart">
//  <i class="fa-solid fa-cart-plus icon action" title="Add item to cart"></i>
//</div>
//</article>