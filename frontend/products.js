async function loadProducts() {

    const response = await fetch(
    "http://localhost:8080/api/products"
    );

    const products = await response.json();

    const container =
    document.getElementById(
            "products-container"
    );

    products.forEach(product => {

        container.innerHTML += `

        <div class="product-card">

            <img src="${product.imageUrl}">

            <div class="product-info">

                <h3>${product.name}</h3>

                <p>₹${product.price}</p>

                <button
                onclick='addToCart(
                ${JSON.stringify(product)}
                )'>

                Add To Cart

                </button>

            </div>

        </div>
        `;
    });
}

loadProducts();