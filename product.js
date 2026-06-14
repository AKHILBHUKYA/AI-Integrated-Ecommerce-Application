const products = [
    {
        id: 1,
        name: "Gaming Laptop",
        price: 75000,
        image: "https://images.unsplash.com/photo-1496181133206-80ce9b88a853"
    },
    {
        id: 2,
        name: "Smart Watch",
        price: 5000,
        image: "https://images.unsplash.com/photo-1523275335684-37898b6baf30"
    },
    {
        id: 3,
        name: "Wireless Headphones",
        price: 3500,
        image: "https://images.unsplash.com/photo-1505740420928-5e560c06d30e"
    }
];

const container = document.getElementById("products-container");

products.forEach(product => {

    container.innerHTML += `

    <div class="product-card">

        <img src="${product.image}" alt="${product.name}">

        <div class="product-info">
            <h3>${product.name}</h3>
            <p>₹${product.price}</p>

            <button class="add-cart" onclick="addToCart(${product.id})">
                Add To Cart
            </button>
        </div>

    </div>
    `;
});