async function loadProducts(page) {

    const response = await fetch(

    `http://localhost:8080/api/pagination/${page}`

    );

    const data = await response.json();

    const container =
    document.getElementById(
            "pagination-products"
    );

    container.innerHTML = "";

    data.content.forEach(product => {

        container.innerHTML += `

        <div class="product-card">

            <h3>${product.name}</h3>

            <p>₹${product.price}</p>

        </div>
        `;
    });
}

loadProducts(0);