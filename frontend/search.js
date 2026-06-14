async function searchProducts() {

    const keyword =
    document.getElementById("search-input").value;

    const response = await fetch(

    `http://localhost:8080/api/search/${keyword}`

    );

    const products = await response.json();

    const results =
    document.getElementById("search-results");

    results.innerHTML = "";

    products.forEach(product => {

        results.innerHTML += `

        <div class="product-card">

            <h3>${product.name}</h3>

            <p>₹${product.price}</p>

            <p>${product.category}</p>

        </div>
        `;
    });
}