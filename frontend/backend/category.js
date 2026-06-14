async function loadCategory(category) {

    const response = await fetch(

    `http://localhost:8080/api/category/${category}`

    );

    const products = await response.json();

    const container =
    document.getElementById("category-products");

    container.innerHTML = "";

    products.forEach(product => {

        container.innerHTML += `

        <div class="product-card">

            <h3>${product.name}</h3>

            <p>₹${product.price}</p>

        </div>
        `;
    });
}